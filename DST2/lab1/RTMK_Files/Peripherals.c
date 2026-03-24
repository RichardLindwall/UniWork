#include "system_sam3x.h"
#include "at91sam3x8.h"

#define AT91C_PIOA_AIMER (AT91_CAST(AT91_REG *)0x400E0EB0)
#define AT91C_PIOA_DIFSR (AT91_CAST(AT91_REG *)0x400E0E84)

void setup(){
  *AT91C_PMC_PCER = (0xF<<11);

  //Enable button on port A
  *AT91C_PIOA_PER = (1<<14);
  *AT91C_PIOA_ODR = (1<<14);
  *AT91C_PIOA_PPUER = (1<<14);

  *AT91C_PIOA_IER = (1<<14);
  *AT91C_PIOA_AIMER = (1<<14); //Enable additional interrupt modes
  *AT91C_PIOA_IFER = (1<<14); //Enable interrupt for falling edge only (button is pressed down)
  *AT91C_PIOA_DIFSR = (1<<14); //Enable debouncing filter

  NVIC_ClearPendingIRQ(PIOA_IRQn);
  NVIC_SetPriority(PIOA_IRQn, 1);
  NVIC_EnableIRQ(PIOA_IRQn);
  
  //Enable LEDs
  *AT91C_PIOC_PER = (0xF<<1);
  *AT91C_PIOC_OER = (0xF<<1);
  *AT91C_PIOC_PPUDR = (0xF<<1);

  //Enable button on port D
  *AT91C_PIOD_PER = (1);
  *AT91C_PIOD_ODR = (1);
  *AT91C_PIOD_PPUER = (1);
  *AT91C_PIOD_CODR = (1);
}

void turn_on_led(int index){
  *AT91C_PIOC_SODR = (1<<index);
}

void turn_off_led(int index){
  *AT91C_PIOC_CODR = (1<<index);
}

void flash_led(int index){
  turn_on_led(index);
  for(int i = 0; i < 8000; i++){
    for(int j = 0; j < 100; j++){}
  }
  turn_off_led(index);
  for(int i = 0; i < 8000; i++){
    for(int j = 0; j < 100; j++){}
  }
}

void compute_primes(){
  volatile long x, y, n=4000;
  unsigned int isprime;
  for(x = 2; x < n; x++) {
    isprime = 1;
    for(y = 2; y <= x; y++) {
      if((x % y) == 0) {
      isprime = 0;
      break;
      }
    }
  }
}

int read_button_D(){
  if((*AT91C_PIOD_PDSR & 1) == 1){
    return 0;
  } else {
    return 1;
  }
}

