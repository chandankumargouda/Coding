#include<stdio.h>
int main(){
    int array[4]={1,2,3,4};
    int max=-1;
    for(int i=0;i<4;i++){
      if(max<array[i]) ;
      max=array[i];
    }
    printf("%d",max);
    return 0;
}
