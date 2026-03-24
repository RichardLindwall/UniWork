#include "kernel_functions.h"

void insertFirst(struct _list *lst, struct l_obj *obj){
  if(lst == NULL || obj == NULL) {return;}
    if(lst->pHead == NULL){                                                     //Check if list is empty
        lst->pHead = obj;                                                       //Set head to object
        lst->pTail = obj;                                                       //Set tail to object
    } else {
        lst->pHead->pPrevious = obj;                                            //Set head's previous to object
        obj->pNext = lst->pHead;                                                //Set object's next to head
        lst->pHead = obj;                                                       //Set head to object
    }
}

void insertLast(struct _list *lst, struct l_obj *obj){
  if(lst == NULL || obj == NULL) {return;}
    if(lst->pHead == NULL){                                                     //Check if list is empty
        lst->pHead = obj;                                                       //Set head to object
        lst->pTail = obj;                                                       //Set tail to object
    } else {
        lst->pTail->pNext = obj;                                                //Set tail's next to object
        obj->pPrevious = lst->pTail;                                            //Set object's previous to tail
        lst->pTail = obj;                                                       //Set tail to object
    }
}

void insertLastmBox(struct _mailbox *mBox, struct msgobj *msg){
  if(mBox == NULL || msg == NULL) {return;}
    if(mBox->pHead == NULL){                                                    //Check if list is empty
        mBox->pHead = msg;                                                      //Set head to object
        mBox->pTail = msg;                                                      //Set tail to object
    } else {
        mBox->pTail->pNext = msg;                                               //Set tail's next to object
        msg->pPrevious = mBox->pTail;                                           //Set object's previous to tail
        mBox->pTail = msg;                                                      //Set tail to object
    }
    mBox->nMessages++;
}

void deleteFirstmBox(mailbox *mBox){ 
  if(mBox == NULL) {return;}
    if(mBox->pHead == NULL) return;
    if(mBox->pHead == mBox->pTail){
        free(mBox->pHead);
        mBox->pHead = NULL;
        mBox->pTail = NULL;
    } else {
        mBox->pHead = mBox->pHead->pNext;
        free(mBox->pHead->pPrevious);
        mBox->pHead->pPrevious = NULL;
    }
    mBox->nMessages--;
}

void insertInOrder(struct _list *lst, struct l_obj *obj){
  if(lst == NULL || obj == NULL) {return;}
  if(obj->pTask == NULL) {return;}
    if(lst->pHead == NULL) {insertFirst(lst, obj); return;}                     //Use insertFirst if list is empty

    struct l_obj *tempPtr = lst->pHead;
    while(obj->pTask->Deadline >= tempPtr->pTask->Deadline){                    //Move forward until a smaller value is found or end of list is reached
        tempPtr = tempPtr->pNext;
        if(tempPtr == NULL) break;
    }

    if(tempPtr == NULL) {                                                       //Object has the smallest value and will be placed at the tail of the list
        insertLast(lst, obj);
    } else if(tempPtr->pPrevious == NULL){                                      //Object has the largest value and will be placed at the head of the list
        insertFirst(lst, obj);
    } else {
        obj->pNext = tempPtr;
        obj->pPrevious = tempPtr->pPrevious;
        tempPtr->pPrevious->pNext = obj;
        tempPtr->pPrevious = obj;
    }
}

struct l_obj *extract(struct _list *lst){
  if(lst == NULL) {return NULL;}
    if(lst->pHead == NULL) return NULL;
    struct l_obj *tempPtr = lst->pHead;
    if(lst->pHead->pNext == NULL){                                              //Remove element if it's the only one in the list  
        lst->pHead = NULL;
        lst->pTail = NULL;
    } else {
        lst->pHead = lst->pHead->pNext;                                         //Move head pointer to the second element in the list
        lst->pHead->pPrevious->pNext = NULL;                                    //Set old head's next to null
        lst->pHead->pPrevious = NULL;                                           //Set new head's previous to null
    }
    return tempPtr;
}

void removeLast(struct _list *lst){
  if(lst == NULL) {return;}
    if(lst->pHead == NULL) return;                                              //Do nothing if list is empty
    if(lst->pHead->pNext == NULL){                                              //Remove element if it's the only one in the list  
        lst->pHead = NULL;
        lst->pTail = NULL;
    } else {
        lst->pTail = lst->pTail->pPrevious;                                     //Move tail pointer to the second last element in the list
        lst->pTail->pNext->pPrevious = NULL;                                    //Set old tail's previous to null
        lst->pTail->pNext = NULL;                                               //Set new tail's next to null
    }
}

struct l_obj *extractNode(struct _list *lst, struct l_obj *obj){
  if(lst == NULL || obj == NULL) {return NULL;}
    if(lst->pHead == NULL) return NULL;                                         //Do nothing if list is empty
    struct l_obj *tempPtr = lst->pHead;
    if(tempPtr == obj) return extract(lst);                                     //Remove element if it is the head of the list
    while(tempPtr != obj && tempPtr != NULL){                                   //Find correct node in list
      tempPtr = tempPtr->pNext;
    }
    if(tempPtr != NULL) {
      if(tempPtr == lst->pTail){
        removeLast(lst);
        tempPtr->pPrevious = NULL;
        return tempPtr;
      } else {
        tempPtr->pPrevious->pNext = tempPtr->pNext;
        tempPtr->pNext->pPrevious = tempPtr->pPrevious;
        tempPtr->pNext = NULL;
        tempPtr->pPrevious = NULL;
        return tempPtr;
      }
    } else return NULL;
}