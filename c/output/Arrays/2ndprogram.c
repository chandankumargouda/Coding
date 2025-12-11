#include<stdio.h>
int main(){
    int array[4]={1,2,3,4};
    int sum=1;
    for(int i=0;i<4;i++)
    {
        sum*=array[i];
      printf("  sum %d",sum);
    }  
    return 0;
}