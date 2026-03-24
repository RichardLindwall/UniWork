#include "kernel_functions.h"
#include "DLL.h"


uint Ticks; /* global sysTick counter */
int KernelMode; /* can be equal to either INIT or RUNNING (constants defined in �kernel_functions.h�)*/
TCB *PreviousTask, *NextTask; /* Pointers to previous and next running tasks */
list *ReadyList, *WaitingList, *TimerList;

void idle(){while(1);} //idle task


exception init_kernel (void) {
  exception status = OK;
  Ticks = 0;
  ReadyList = (list *) calloc(1, sizeof(list));
  if (ReadyList == NULL){status = FAIL;}
  WaitingList = (list *) calloc(1, sizeof(list));
  if (WaitingList == NULL){status = FAIL;}
  TimerList = (list *) calloc(1, sizeof(list));
  if (TimerList == NULL){status = FAIL;}
  KernelMode = INIT;
  create_task(idle, UINT_MAX);
  return status;
}


exception create_task (void (*taskBody)(), unsigned int deadline) {
  exception status = OK;
  TCB *new_tcb;
  new_tcb = (TCB *) calloc (1, sizeof(TCB));
  /* you must check if calloc was successful or not! */
  if (new_tcb == NULL){
    free(new_tcb);
    status = FAIL;
  }
 
  new_tcb->PC = taskBody;
  new_tcb->SPSR = 0x21000000;
  new_tcb->Deadline = deadline;

  new_tcb->StackSeg [STACK_SIZE - 2] = 0x21000000;
  new_tcb->StackSeg [STACK_SIZE - 3] = (unsigned int) taskBody;
  new_tcb->SP = &(new_tcb->StackSeg [STACK_SIZE - 9]);
  // after the mandatory initialization you can 
  // implement the rest of the suggested pseudocode
  listobj *new_l_obj;
  new_l_obj = (listobj *) calloc (1, sizeof(listobj));
  if (new_l_obj == NULL){
    free(new_l_obj);
    free(new_tcb);
    status = FAIL;
  } else {
    new_l_obj->pTask = new_tcb;
    if(KernelMode == INIT) {
      insertInOrder(ReadyList, new_l_obj);
      return status;
    } else {
      isr_off();
      PreviousTask = NextTask;
      insertInOrder(ReadyList, new_l_obj);
      NextTask = ReadyList->pHead->pTask;
      SwitchContext();
    }
  }
  return status;
}


void run (void) {
  Ticks = 0;
  KernelMode = RUNNING;
  
  NextTask = ReadyList->pHead->pTask;
 
  LoadContext_In_Run();

  /* supplied to you in the assembly file
  * does not save any of the registers
  * but simply restores registers from saved values
  * from the TCB of NextTask
  */
}


void terminate (void) {
  listobj *leavingObj = NULL;
  isr_off();
  leavingObj = extract(ReadyList);
  /* extract() detaches the head node from the ReadyList and
  * returns the list object of the running task */
  NextTask = ReadyList->pHead->pTask;
  switch_to_stack_of_next_task();

  free(leavingObj->pTask);
  free(leavingObj);
  LoadContext_In_Terminate();
  /* supplied to you in the assembly file
  * does not save any of the registers. Specifically, does not save the
  * process stack pointer (psp), but
  * simply restores registers from saved values from the TCB of NextTask
  * note: the stack pointer is restored from NextTask->SP
  */
}

mailbox* create_mailbox (uint nMessages, uint nDataSize) {
  if (nMessages < 1 || nDataSize < 1 ) {return NULL;}                           //Prevents creation of a non-functioning mailbox
  mailbox *mBox = (mailbox *) calloc (1, sizeof(mailbox));                      //Allocate memory for mailbox
  if (mBox == NULL){
    free(mBox);
    return NULL;
  }
  
  mBox->nMaxMessages = nMessages;                                               //Set all relevant mailbox variables
  mBox->nDataSize = nDataSize;
  mBox->nBlockedMsg = 0;
  mBox->nMessages = 0;
  return mBox;
}

exception remove_mailbox (mailbox* mBox) {
  if(mBox == NULL) {return FAIL;}
  if(mBox->pHead != NULL) {return NOT_EMPTY;}
  free(mBox->pHead);
  free(mBox->pTail);
  free(mBox);
  mBox = NULL;
  return OK;
}

exception send_wait (mailbox* mBox, void* pData) {
  if (mBox == NULL || pData == NULL) {return FAIL;}
  isr_off();
  listobj *temp_l_obj;
  if (mBox->pHead != NULL) {
    if (mBox->pHead->Status == RECEIVER) {                                      //is there a receiving task waiting for a message
      temp_l_obj = mBox->pHead->pBlock;                                         //keeping track of the receiving task node
      memcpy(mBox->pHead->pData, pData, mBox->nDataSize);                       //copy sender's data to receiver
      deleteFirstmBox(mBox);
      mBox->nBlockedMsg--;
    
      PreviousTask = NextTask;                                                  //update tasks
      insertInOrder(ReadyList, extractNode(WaitingList, temp_l_obj));
      NextTask = ReadyList->pHead->pTask;
    } else if (mBox->pHead->pBlock != NULL) {
      msg *msgobj = (msg *) calloc(1, sizeof(msg));                             //allocate memory for message
      if (msgobj == NULL) {
        free(msgobj); 
        return FAIL;
      }
      msgobj->pData = (void *) calloc(1, mBox->nDataSize);
      if (msgobj->pData == NULL) {
        free(msgobj->pData); 
        free(msgobj); 
        return FAIL;
      }
      memcpy(msgobj->pData, pData, mBox->nDataSize);                            //set message's data pointer
      msgobj->pBlock = ReadyList->pHead;                                        //keep track of which task is blocked by this message
      msgobj->Status = SENDER;                                                  //set message as send
      ReadyList->pHead->pMessage = msgobj;
      if (mBox->nMessages == mBox->nMaxMessages) {                              //remove oldest message from mailbox if full
        deleteFirstmBox(mBox);
        mBox->nBlockedMsg--;
      }
      insertLastmBox(mBox, msgobj);                                             //add message to mailbox
      mBox->nBlockedMsg++;
    
      PreviousTask = NextTask;                                                  //update tasks
      temp_l_obj = extract(ReadyList);
      insertLast(WaitingList, temp_l_obj);
      NextTask = ReadyList->pHead->pTask;
    } else {return FAIL;}
  } else {
    msg *msgobj = (msg *) calloc(1, sizeof(msg));                               //allocate memory for message
    if (msgobj == NULL) {
      free(msgobj); 
      return FAIL;
    }
    msgobj->pData = (void *) calloc(1, mBox->nDataSize);
    if (msgobj->pData == NULL) {
      free(msgobj->pData); 
      free(msgobj); 
      return FAIL;
    }
    memcpy(msgobj->pData, pData, mBox->nDataSize);                              //set message's data pointer
    msgobj->pBlock = ReadyList->pHead;                                          //keep track of which task is blocked by this message
    msgobj->Status = SENDER;                                                    //set message as send
    ReadyList->pHead->pMessage = msgobj;
    if (mBox->nMessages == mBox->nMaxMessages) {                              //remove oldest message from mailbox if full
      deleteFirstmBox(mBox);
      mBox->nBlockedMsg--;
    }
    insertLastmBox(mBox, msgobj);                                               //add message to mailbox
    mBox->nBlockedMsg++;
    
    PreviousTask = NextTask;                                                    //update tasks
    temp_l_obj = extract(ReadyList);
    insertLast(WaitingList, temp_l_obj);
    NextTask = ReadyList->pHead->pTask;
  }
  
  SwitchContext();
  
  if (ReadyList->pHead->pTask->Deadline < ticks()) {
    isr_off();
    if (mBox->pHead == ReadyList->pHead->pMessage) {
      deleteFirstmBox(mBox);
    }
    isr_on();
    return DEADLINE_REACHED;
  } else {
    return OK;
  }
}

exception receive_wait (mailbox* mBox, void* pData) {
  if (mBox == NULL || pData == NULL) {return FAIL;}
  isr_off();
  listobj *temp_l_obj;
  msg *temp_msg_obj = NULL;
  if (mBox->pHead != NULL) {
    if (mBox->pHead->Status == SENDER) {
      temp_l_obj = mBox->pHead->pBlock;                                         //keeping track of the sending task node
      temp_msg_obj = mBox->pHead;                                               //keeping track of sender message
      memcpy(pData, mBox->pHead->pData, mBox->nDataSize);                       //copy sender's data to receiver
      deleteFirstmBox(mBox);
    
      if (temp_l_obj != NULL) {
        mBox->nBlockedMsg--;
        PreviousTask = NextTask;                                                //update tasks
        insertInOrder(ReadyList, extractNode(WaitingList, temp_l_obj)); 
        NextTask = ReadyList->pHead->pTask;
      } else {
        free(temp_msg_obj->pData);
      }
    } else {
      msg *msgobj = (msg *) calloc(1, sizeof(msg));                             //allocate memory for message
      if (msgobj == NULL) {
        free(msgobj); 
        return FAIL;
      }
      msgobj->pData = pData;
      msgobj->pBlock = ReadyList->pHead;                                        //keep track of which task is blocked by this message
      msgobj->Status = RECEIVER;                                                //set message as receive
      ReadyList->pHead->pMessage = msgobj;
      
      if (mBox->nMessages == mBox->nMaxMessages) {                              //remove oldest message from mailbox if full
        deleteFirstmBox(mBox);
        mBox->nBlockedMsg--;
      }
      insertLastmBox(mBox, msgobj);                                             //add message to mailbox
      mBox->nBlockedMsg++;
    
      PreviousTask = NextTask;                                                  //update tasks
      temp_l_obj = extract(ReadyList);
      insertLast(WaitingList, temp_l_obj);
      NextTask = ReadyList->pHead->pTask;
    }
  } else {
    msg *msgobj = (msg *) calloc(1, sizeof(msg));                               //allocate memory for message
    if (msgobj == NULL) {
      free(msgobj); 
      return FAIL;
    }
    msgobj->pData = pData;
    msgobj->pBlock = ReadyList->pHead;                                          //keep track of which task is blocked by this message
    msgobj->Status = RECEIVER;                                                  //set message as receive
    ReadyList->pHead->pMessage = msgobj;
    if (mBox->nMessages == mBox->nMaxMessages) {                              //remove oldest message from mailbox if full
      deleteFirstmBox(mBox);
      mBox->nBlockedMsg--;
    }
    insertLastmBox(mBox, msgobj);                                               //add message to mailbox
    mBox->nBlockedMsg++;
    
    PreviousTask = NextTask;                                                    //update tasks
    temp_l_obj = extract(ReadyList);
    insertLast(WaitingList, temp_l_obj);
    NextTask = ReadyList->pHead->pTask;
  }
  
  SwitchContext();
  
  if (ReadyList->pHead->pTask->Deadline < ticks()) {
    isr_off();
    if (mBox->pHead == ReadyList->pHead->pMessage) {
      deleteFirstmBox(mBox);
    }
    isr_on();
    return DEADLINE_REACHED;
  } else {
    return OK;
  }
}

exception send_no_wait (mailbox* mBox, void* pData) {
  if (mBox == NULL || pData == NULL) {return FAIL;}
  isr_off();
  listobj *temp_l_obj;
  if (mBox->pHead != NULL) {
    if (mBox->pHead->Status == RECEIVER) {                                      //is there a receiving task waiting for a message
      temp_l_obj = mBox->pHead->pBlock;                                         //keeping track of the receiving task node
      memcpy(mBox->pHead->pData, pData, mBox->nDataSize);                       //copy sender's data to receiver
      deleteFirstmBox(mBox);
      mBox->nBlockedMsg--;
    
      PreviousTask = NextTask;                                                  //update tasks
      insertInOrder(ReadyList, extractNode(WaitingList, temp_l_obj)); 
      NextTask = ReadyList->pHead->pTask;
      SwitchContext();
    } else if (mBox->pHead->pBlock == NULL) {
      msg *msgobj = (msg *) calloc(1, sizeof(msg));                             //allocate memory for message
      if (msgobj == NULL) {
        free(msgobj); 
        return FAIL;
      }
      msgobj->pData = (void *) calloc(1, mBox->nDataSize);
      if (msgobj->pData == NULL) {
        free(msgobj->pData); 
        free(msgobj); 
        return FAIL;
      }
      memcpy(msgobj->pData, pData, mBox->nDataSize);                            //set message's data pointer
      msgobj->Status = SENDER;                                                  //set message as send
      ReadyList->pHead->pMessage = msgobj;
    
      if (mBox->nMessages == mBox->nMaxMessages) {                              //remove oldest message from mailbox if full
        deleteFirstmBox(mBox);
      }
      insertLastmBox(mBox, msgobj);                                             //add message to mailbox
    } else {return FAIL;}
  } else {
      msg *msgobj = (msg *) calloc(1, sizeof(msg));                             //allocate memory for message
      if (msgobj == NULL) {
        free(msgobj); 
        return FAIL;
      }
      msgobj->pData = (void *) calloc(1, mBox->nDataSize);
      if (msgobj->pData == NULL) {
        free(msgobj->pData); 
        free(msgobj); 
        return FAIL;
      }
      memcpy(msgobj->pData, pData, mBox->nDataSize);                            //set message's data pointer
      msgobj->Status = SENDER;                                                  //set message as send
      ReadyList->pHead->pMessage = msgobj;
    
      if (mBox->nMessages == mBox->nMaxMessages) {                              //remove oldest message from mailbox if full
        deleteFirstmBox(mBox);
      }
      insertLastmBox(mBox, msgobj);                                             //add message to mailbox
  }
  
  return OK;
}

exception receive_no_wait (mailbox* mBox, void* pData) {
  if (mBox == NULL || pData == NULL) {return FAIL;}
  isr_off();
  listobj *temp_l_obj;
  msg *temp_msg_obj;
  if (mBox->pHead != NULL) {
    if (mBox->pHead->Status == SENDER) {
      temp_l_obj = mBox->pHead->pBlock;                                         //keeping track of the sending task node
      temp_msg_obj = mBox->pHead;                                               //keeping track of sender message
      memcpy(pData, mBox->pHead->pData, mBox->nDataSize);                       //copy sender's data to receiver
      deleteFirstmBox(mBox);
    
      if (temp_l_obj != NULL) {
        mBox->nBlockedMsg--;
        PreviousTask = NextTask;                                                //update tasks
        insertInOrder(ReadyList, extractNode(WaitingList, temp_l_obj));
        NextTask = ReadyList->pHead->pTask;
        SwitchContext();
      } else {
        free(temp_msg_obj->pData);
      }
    } else {
      return FAIL;
    }
  } else {
    return FAIL;
  }
  return OK;
}

exception wait (uint nTicks) {
  isr_off();
  PreviousTask = NextTask;
  listobj *temp_l_obj = extract(ReadyList);
  temp_l_obj->nTCnt = ticks() + nTicks;
  insertLast(TimerList, temp_l_obj); 
  NextTask = ReadyList->pHead->pTask;
  SwitchContext();
  
  if (ReadyList->pHead->pTask->Deadline < ticks()) {
    return DEADLINE_REACHED;
  } else {
    return OK;
  }
}

void set_ticks (uint nTicks) {
  Ticks = nTicks;
}

uint ticks (void) {
  return Ticks;
}

uint deadline (void) {
  return ReadyList->pHead->pTask->Deadline;
}

void set_deadline (uint deadline) {
  isr_off();
  listobj *temp_l_obj = extract(ReadyList);
  temp_l_obj->pTask->Deadline = deadline;
  PreviousTask = NextTask;
  insertInOrder(ReadyList, temp_l_obj);
  NextTask = ReadyList->pHead->pTask;
  SwitchContext();
}
                   
void TimerInt(){ 
  Ticks++;
  
  //check timerlist for functions that are ready for execution or have expired deadlines
  listobj *temp_l_obj = TimerList->pHead;
  listobj *temp_l_obj2;
  while (temp_l_obj != NULL) {
    if (temp_l_obj->nTCnt < ticks() || temp_l_obj->pTask->Deadline < ticks()) {
      temp_l_obj2 = temp_l_obj->pNext;
      PreviousTask = NextTask;
      insertInOrder(ReadyList, extractNode(TimerList, temp_l_obj)); 
      NextTask = ReadyList->pHead->pTask;
      temp_l_obj = temp_l_obj2;
    } else {
      temp_l_obj = temp_l_obj->pNext;
    }
  }
  
  //check waitinglist for functions that have expired deadlines
  temp_l_obj = WaitingList->pHead;
  while (temp_l_obj != NULL) { 
    if (temp_l_obj->pTask->Deadline < ticks()) {
      temp_l_obj2 = temp_l_obj->pNext;
      PreviousTask = NextTask;
      insertInOrder(ReadyList, extractNode(WaitingList, temp_l_obj)); 
      NextTask = ReadyList->pHead->pTask;
      temp_l_obj = temp_l_obj2;
    } else {
      temp_l_obj = temp_l_obj->pNext;
    }
  }
};