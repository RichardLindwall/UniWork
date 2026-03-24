//First simple test for lab 1

//#include <stdio.h>
//
//#include "system_sam3x.h"
//#include "at91sam3x8.h"
//#include "kernel_functions.h"
//
//void task2(void) {
//  for(int i = 10; i < 20; i++){
//    isr_off();
//    printf("%d \n", i);
//    isr_on();
//  }
//  terminate();
//}
//
//void task1(void) {
//  create_task(task2, 200);
//  for(int i = 0; i < 10; i++){
//    isr_off();
//    printf("%d \n", i);
//    isr_on();
//  }
//  terminate();
//}
//
//int main()
//{
//  SystemInit();
//  SysTick_Config(100000);
//  SCB->SHP[((uint32_t)(SysTick_IRQn) & 0xF)-4] = (0xE0);
//  isr_off(); // Disable Interrupts
//
//  init_kernel(); // Kernel initialization function you have to implement as a part of Task Administration
//
//  // your code to test the implemented kernel
//  create_task(task1, 100);
//  
//
//  run(); // starts the kernel & enables interrupts you have to implement as a part of Task Administration
//  
//  return 0;
//}

//Second more advanced test for lab 1

//#include "system_sam3x.h"
//#include "at91sam3x8.h"
//#include "kernel_functions.h"
////may be you need to include your own library files here!!
//
//
//unsigned int g0=0, g1=0, g2=0, g3=1; /* gate flags for various stages of unit test */
//
//unsigned int low_deadline  = 1000;    
//unsigned int high_deadline = 100000;
//
//#define create_count_from_main_MAX  10
//#define create_count_from_task2_MAX 10
//
//
//void task_body_1(){
//  terminate();
//}
//
//void task_body_2(){
//  exception           return_value;
//  unsigned int        recursion_count_upon_entry;
//  static unsigned int recursion_depth_left  = create_count_from_task2_MAX;
//  static unsigned int count_recursive_calls = 0;
//
//  count_recursive_calls++;
//  recursion_depth_left--;
//  if (recursion_depth_left > 0)
//  {
//    recursion_count_upon_entry = count_recursive_calls;
//    return_value = create_task( task_body_2, high_deadline - 10 * count_recursive_calls );
//                   /* simply a way of creating tasks with tighter deadlines than
//                    * the currenty running task
//                    */
//    if ( return_value == OK)
//    {
//      if ( count_recursive_calls <= recursion_count_upon_entry )
//      {
//        g2 = FAIL;
//      }
//      else
//      {
//        g2 = OK;
//      }
//    }
//    else
//    {
//      g2 = FAIL;
//    }
//  }
//  else
//  {
//    if (  count_recursive_calls == create_count_from_task2_MAX )
//    {
//      g2 = OK;
//    }
//    else
//    {
//      g2 = FAIL;
//    }
//  }
//  g3 = g3 * g2;
//  terminate();
//}
//
//void task_body_3(){
//  if ( g3 == OK )
//  {
//    while(1) 
//    { 
//        /* Alles Gut ! This unit test has been passed */
//    }
//  }
//  else
//  {
//    while(1)
//    {  
//      /* failed */
//    }
//  }
//}
//
//void main()
//{
//  SystemInit(); 
//  SysTick_Config(100000); 
//  SCB->SHP[((uint32_t)(SysTick_IRQn) & 0xF)-4] =  (0xE0);      
//  isr_off();
//  
//  g0 = OK;
//  exception retVal = init_kernel(); 
//  if ( retVal != OK ) { g0 = FAIL; while(1) { /* no use going further */  } }
//  
//  if ( ReadyList->pHead != ReadyList->pTail ) { g0 = FAIL ;}
//  if ( WaitingList->pHead != WaitingList->pTail )    { g0 = FAIL ;}
//  if (   TimerList->pHead !=   TimerList->pTail )    { g0 = FAIL ;}
//    
//  if ( g0 != OK ) { while(1) { /* no use going further */  } }
//
//  unsigned int    i, *sPtr, *lowEndPtr, *highEndPtr ;
//  listobj        *nextListObj;
//
//  g1 = OK;
//  for ( i = 1 ; i <= create_count_from_main_MAX ; i++ )
//  {
//      retVal = create_task( task_body_1 , low_deadline + i);
//      if ( retVal == OK )
//      { 
//        if(i == 1)
//          nextListObj = ReadyList->pHead;
//        else
//          nextListObj = nextListObj->pNext;
//        // check whether the SP is pointing inside the stack
//        sPtr         =     nextListObj->pTask->SP;   
//        lowEndPtr    =  & ( nextListObj->pTask->StackSeg[0] ); 
//        highEndPtr   =  & ( nextListObj->pTask->StackSeg[STACK_SIZE -1] ); 
//        if (  lowEndPtr >= sPtr  ||  sPtr >= highEndPtr   ) { g1 = FAIL; break;} 
//        // check whether the stack frame matches the PC and SPSR fields
//        lowEndPtr  = (unsigned int*) ( (unsigned int) sPtr + (unsigned int) 24 );   // where PC  should be stored
//        highEndPtr = (unsigned int*) ( (unsigned int) sPtr + (unsigned int) 28 );   // where PSR should be stored
//        if ( (unsigned int) nextListObj->pTask->PC   != (unsigned int) (  *lowEndPtr )   ) { g1 = FAIL; break;} 
//        if ( (unsigned int) nextListObj->pTask->SPSR != (unsigned int) ( *highEndPtr )   ) { g1 = FAIL; break;} 
//        if ( (unsigned int) nextListObj->pTask->PC == (unsigned int) 0 )                   { g1 = FAIL; break;}
//        // is the newly created task here ?
//        if ( (unsigned int) nextListObj->pTask->Deadline != (unsigned int) ( low_deadline + i ) ) { g1 = FAIL; break;}
//        // advance to create the next task and examine its TCB
//      }
//      else{ g1 = FAIL; break; }
//  }
//  if ( g1 !=  OK ) { while(1) { /* no use going further */  } }
//  
//  
//  /* now we shall set up a task to test how create_task works when called during run time */
//  g3 = 1; g2 = 0;
//  retVal = create_task( task_body_2 , high_deadline );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//  
//  retVal = create_task( task_body_3 , 8*high_deadline );
//           // should have a priority higher than the idle task, but lower than all else
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//  
//  run();
//  
//  while(1){ /* something is wrong with run */}
//}

//First test for lab 2

//#include "system_sam3x.h"
//#include "at91sam3x8.h"
//
//#include "kernel_functions.h"
//
//
//unsigned int g0=0, g1=0, g2=0, g3=1, g5 = 0, g6 = 0; 
//// gate flags for various stages of unit test 
//
//unsigned int low_deadline  = 1000;    
//unsigned int high_deadline = 100000;
//
//mailbox *charMbox; 
//mailbox *intMbox; 
//mailbox *floatMbox;
//
//
//void task_body_1(){
//  char  varChar_t1;
//  int   retVal_t1, varInt_t1;
//  float varFloat_t1; 
//  
//  // test on an empty mailbox
//  retVal_t1 = receive_no_wait(charMbox, &varChar_t1);
//  if ( retVal_t1 != FAIL ) { g1 = FAIL; while(1) {}}
//  retVal_t1 = receive_no_wait(charMbox, &varChar_t1);
//  if ( retVal_t1 != FAIL ) { g1 = FAIL; while(1) {}}
//  retVal_t1 = receive_no_wait(charMbox, &varChar_t1);
//  if ( retVal_t1 != FAIL ) { g1 = FAIL; while(1) {}}
//
//  // now send
//  varChar_t1 = 'a';
//  retVal_t1 = send_no_wait(charMbox, &varChar_t1);
//  if ( retVal_t1 != OK ) 
//  {    
//      g1 = FAIL; 
//      while(1) {}
//  }
//  varChar_t1 = 'b';
//  retVal_t1 = send_no_wait(charMbox, &varChar_t1);
//  if ( retVal_t1 != OK ) 
//  {    
//      g1 = FAIL; 
//      while(1) {}
//  }
//  varChar_t1 = 'c';
//  retVal_t1 = send_no_wait(charMbox, &varChar_t1);
//  if ( retVal_t1 != OK ) 
//  {    
//      g1 = FAIL; 
//      while(1) {}
//  }
//
//  // now read
//  retVal_t1 = receive_no_wait(charMbox, &varChar_t1);
//  if ( retVal_t1 == OK ) 
//  { 
//    if (varChar_t1 != 'a')
//    { 
//      g1 = FAIL; 
//      while(1) {}
//    }
//  }
//  else {while(1) {}}
//  
//  retVal_t1 = receive_no_wait(charMbox, &varChar_t1);
//  if ( retVal_t1 == OK ) 
//  { 
//    if (varChar_t1 != 'b')
//    { 
//      g1 = FAIL; 
//      while(1) {}
//    }
//  }
//  else {while(1) {}}
//  
//  retVal_t1 = receive_no_wait(charMbox, &varChar_t1);
//  if ( retVal_t1 == OK ) 
//  { 
//    if (varChar_t1 != 'c')
//    { 
//      g1 = FAIL; 
//      while(1) {}
//    }
//  }
//  else {while(1) {}}
//
//  varInt_t1 = 100;
//  retVal_t1 = send_wait( intMbox, &varInt_t1 );
//  if ( retVal_t1 != OK )  {while(1) {}}
//  
//  g3 = FAIL;
//  varFloat_t1 = 3.14159;
//  retVal_t1 = send_wait( floatMbox, &varFloat_t1 );
//  if ( retVal_t1 == OK )  {while(1) {}}
//  else { g3 = OK; }
//  
//  terminate();  /* if communication calls in this task worked */
//  
//}
//
//void task_body_2(){
//  int                 retVal_t2;
//  int                 varInt_t2; 
//
//  retVal_t2 = receive_wait( intMbox, &varInt_t2 );
//  if ( varInt_t2 != 100 )  {while(1) {}}
//
//  retVal_t2 = receive_wait( intMbox, &varInt_t2 );
//  if ( varInt_t2 != 500 )  {while(1) {}}
//  
//  while(1)
//  {
//    if ( g3 == OK) break;
//  }
//  
//  while(1) 
//    { 
//        /* Alles Gut ! This unit test has been passed */
//    }
//}
//
//void task_body_3(){
//  int                 retVal_t3;
//  int                 varInt_t3;
//
//  varInt_t3 = 500;
//  retVal_t3 = send_wait( intMbox, &varInt_t3 );
// 
//  terminate();   
//}
//
//void task_body_4(){
//  int                 retVal_t4;
//  int               varInt_t4 = 0;
//  
//  retVal_t4 = wait (900);
//  if ( retVal_t4 !=  OK ) { while(1) { /* no use going further */  } }
//  
//  retVal_t4 = receive_wait( intMbox, &varInt_t4 );
//  if ( varInt_t4 != 255)  {while(1) {}}
//  
//  retVal_t4 = wait (4000); 
//  if ( retVal_t4 !=  DEADLINE_REACHED ) { while(1) { /* no use going further */  } }
//  terminate();   
//}
//
//void task_body_5(){
//  int                 retVal_t5;
//  int               varInt_t5 = 255;
//
//  retVal_t5 = send_wait( intMbox, &varInt_t5 );
//  if ( retVal_t5 != OK)  {while(1) {}}
//  
//  retVal_t5 = wait (200);
//  if ( retVal_t5 !=  OK ) { while(1) { /* no use going further */  } }
//  
//  terminate();   
//}
//
//void task_body_6(){
//  int retVal_t6;
//  int varInt_t6 = 0;
//  
//  retVal_t6 = receive_wait(intMbox, &varInt_t6);
//  if ( varInt_t6 != 69 )  {while(1) {}}
//  
//  terminate();
//}
//
//void task_body_7(){
//  int retVal_t7;
//  int varInt_t7 = 69;
//  
//  retVal_t7 = send_wait(intMbox, &varInt_t7);
//  if ( retVal_t7 != OK) {while(1) {}}
//  
//  terminate();
//}
//
//void main()
//{
//  SystemInit(); 
//  SysTick_Config(100000); 
//  SCB->SHP[((uint32_t)(SysTick_IRQn) & 0xF)-4] =  (0xE0);      
//  isr_off();
//  
//  g0 = OK;
//  exception retVal = init_kernel(); 
//  if ( retVal != OK ) { g0 = FAIL; while(1) { /* no use going further */  } }
//  
//  if ( ReadyList->pHead != ReadyList->pTail ) { g0 = FAIL ;}
//  if ( WaitingList->pHead != WaitingList->pTail )    { g0 = FAIL ;}
//  if (   TimerList->pHead !=   TimerList->pTail )    { g0 = FAIL ;}
//    
//  if ( g0 != OK ) { while(1) { /* no use going further */  } }
//  
//  charMbox = create_mailbox( 3 , sizeof(char) );
//  if ( retVal == NULL )
//  { 
//    g1 = FAIL; while(1) {  }
//  }
//   
//  intMbox = create_mailbox( 3 , sizeof(int) );
//  if ( retVal == NULL )
//  { 
//    g1 = FAIL; while(1) {  }
//  }
//
//  floatMbox = create_mailbox( 3 , sizeof(float) );
//  if ( retVal == NULL )
//  { 
//    g1 = FAIL; while(1) {  }
//  }
//
//  retVal = create_task( task_body_1 , low_deadline );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//  
//  retVal = create_task( task_body_2 , 8*high_deadline );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//
//  retVal = create_task( task_body_3 , 2*low_deadline );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//  
//  retVal = create_task( task_body_4 , 3*low_deadline );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//  
//  retVal = create_task( task_body_5 , 4*low_deadline );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//  
//  retVal = create_task( task_body_6 , 900 );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//  
//  retVal = create_task( task_body_7 , 950 );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//  
//  g3 =FAIL;
//  run();
//  
//  while(1){ /* something is wrong with run */}
//}

//#include "system_sam3x.h"
//#include "at91sam3x8.h"
//
//#include "kernel_functions.h"
//#include "Peripherals.h"
//
//unsigned int task_1_deadline = 10000, task_2_deadline = 11000,
//             task_3_deadline = 12000, task_4_deadline = 1000;
//
//unsigned int g0=0; 
//// gate flags for various stages of unit test  
//
//mailbox *input_events, *inter_comm;
//
//void task_1(){
//  while(1){ // periodic task
//    turn_on_led(1);
//    compute_primes();
//    int i;
//    for(i=0;i<3;i++) flash_led(1);
//    exception r= wait(8000); //wait before repetition
//    set_deadline(task_1_deadline+ticks()); //update deadline
//  }
//}
//
//void task_2(){
//  while(1){ // periodic task
//    turn_on_led(2);
//    bool pressed = 1;
//    exception i_ex = receive_wait(input_events, &pressed);
//    if(pressed == 0){
//      int i;
//      for(i=0;i<3;i++) flash_led(2);
//      bool msg = 0;
//      int retVal = send_no_wait(inter_comm, &msg);
//    } else {turn_off_led(2);}
//    set_deadline(task_2_deadline+ticks()); //update deadline
//    exception r= wait(8000); //wait before repetition
//    set_deadline(task_2_deadline+ticks()); //update deadline
//  }
//}
//
//void task_3(){
//  while(1){ // periodic task
//    bool pressed = 1;
//    int retVal = receive_wait(inter_comm, &pressed);
//    if (pressed == 0){
//      turn_on_led(3);
//      compute_primes();
//    }
//    int i;
//    for(i=0;i<3;i++) flash_led(3);
//    exception r= wait(8000); //wait before repetition
//    set_deadline(task_3_deadline+ticks()); //update deadline
//  }
//}
//
//void task_4(){
//  while(1){ // periodic task
//    turn_on_led(4);
//    while(read_button_D()) {
//      flash_led(4);
//    }
//    turn_off_led(4);
//    exception r = wait (10);
//    set_deadline(task_4_deadline+ticks());
//  }
//}
//
//
//
//void main()
//{
//  SystemInit();
//  setup();
//  SysTick_Config(83999); 
//  SCB->SHP[((uint32_t)(SysTick_IRQn) & 0xF)-4] =  (0xE0);      
//  isr_off(); 
//  
//  g0 = OK;
//  exception retVal = init_kernel(); 
//  if ( retVal != OK ) { g0 = FAIL; while(1) { /* no use going further */  } }
//  
//  if ( ReadyList->pHead != ReadyList->pTail ) { g0 = FAIL ;}
//  if ( WaitingList->pHead != WaitingList->pTail )    { g0 = FAIL ;}
//  if (   TimerList->pHead !=   TimerList->pTail )    { g0 = FAIL ;}
//    
//  if ( g0 != OK ) { while(1) { /* no use going further */  } }
//
//  input_events = create_mailbox(3, sizeof(bool));
//  if ( input_events == NULL ) { while(1) { /* no use going further */  } }
//  
//  inter_comm = create_mailbox(3, sizeof(bool));
//  if ( inter_comm == NULL ) { while(1) { /* no use going further */  } }
//  
//  retVal = create_task( task_1 , task_1_deadline );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//  
//  retVal = create_task( task_2 , task_2_deadline );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//
//  retVal = create_task( task_3 , task_3_deadline );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//  
//  retVal = create_task( task_4 , task_4_deadline );
//  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
//
//  run();
//  
//  while(1){ /* something is wrong with run */}
//}
//
//void PIOA_Handler(void){
//  if((*AT91C_PIOA_ISR & (1<<14)) == (1<<14)){
//    bool a = 0;
//    int retVal = send_no_wait(input_events, &a);
//  }
//}

#include "system_sam3x.h"
#include "at91sam3x8.h"

#include "kernel_functions.h"

mailbox *intMbox, *nullMbox;


void task_3(){
  terminate();
}

void task_1(){
  int                 retVal_t1;
  int                 varInt_t1;

  varInt_t1 = 500;
  retVal_t1 = receive_wait( intMbox, &varInt_t1 );
  if ( retVal_t1 !=  OK ) { while(1) { /* no use going further */  } }
  
  if (varInt_t1 == 420) { 
    retVal_t1 = create_task( task_3 , 3000 );
    if ( retVal_t1 !=  OK ) { while(1) { /* no use going further */  } }
    set_deadline(2500);
  } else if (varInt_t1 == 69) {
    set_deadline(5000);
    retVal_t1 = remove_mailbox(intMbox);
    if ( retVal_t1 != OK ) { while(1) { /* no use going further */  } }
    while(1); // stuff works
  } else { while(1) { /* no use going further */  } }
 
  terminate();   
}

void task_2(){
  int                 retVal_t2;
  int                 varInt_t2;

  varInt_t2 = 420;
  retVal_t2 = send_wait( intMbox, &varInt_t2 );
  if ( retVal_t2 !=  OK ) { while(1) { /* no use going further */  } }
  
  retVal_t2 = remove_mailbox(intMbox);
  if ( retVal_t2 == OK ) { while(1) { /* no use going further */  } }
  
  varInt_t2 = 69;
  retVal_t2 = send_wait( intMbox, &varInt_t2 );
  if ( retVal_t2 !=  OK ) { while(1) { /* no use going further */  } }
 
  terminate();   
}


void main() {
  SystemInit(); 
  SysTick_Config(100000); 
  SCB->SHP[((uint32_t)(SysTick_IRQn) & 0xF)-4] =  (0xE0);      
  isr_off();
  
  unsigned int g0 = OK;
  exception retVal = init_kernel(); 
  if ( retVal != OK ) { while(1) { /* no use going further */  } }
  
  if ( ReadyList->pHead != ReadyList->pTail ) { g0 = FAIL ;}
  if ( WaitingList->pHead != WaitingList->pTail )    { g0 = FAIL ;}
  if (   TimerList->pHead !=   TimerList->pTail )    { g0 = FAIL ;}
    
  if ( g0 != OK ) { while(1) { /* no use going further */  } }
  
  intMbox = create_mailbox( 3 , sizeof(int) );
  if ( intMbox == NULL ) { while(1) { /* no use going further */ } }
  nullMbox = NULL;
  
  retVal = remove_mailbox(nullMbox);
  if ( retVal == OK ) { while(1) { /* no use going further */  } }

  retVal = create_task( task_1 , 1000 );
  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
  
  retVal = create_task( task_1 , 1000 );
  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
  
  retVal = create_task( task_2 , 2000 );
  if ( retVal !=  OK ) { while(1) { /* no use going further */  } }
  
  run();
  while(1){ /* something is wrong with run */}
}