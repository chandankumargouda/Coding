#include <stdio.h>
int main() {
   
  for (int i = 1; i <= 5; i++) {
   for (int j= 1; j <= 5; j++) {
    if(i==1&&j || j==1 && i || i==5&&j || j==5&&i){
      printf("*");
    }else{
      printf(" ");
    }
   }
    
    printf("\n");
  }
  return 0;
}