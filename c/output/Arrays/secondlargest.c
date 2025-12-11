#include<stdio.h>
#include<limits.h>
int main(){
    int array[7]={1,2,3,4,5,6,7};
    int max=INT_MIN;
    int smax=INT_MIN;
    for(int i=0;i<7;i++){
      if(max<array[i])
      max=array[i];
    
    for(int i=0;i<7;i++){
      if(smax<array[i]&&array[i]!=max)
      smax=array[i];
    }
    }
    printf("%d",smax);
    return 0;
}

