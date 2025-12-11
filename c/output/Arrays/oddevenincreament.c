#include<stdio.h>
int main(){
    int arr[4]={1,2,3,4};
    for(int i=0;i<4;i++)
    {
        if(i%2!=0) arr[i]*=2;
        else arr[i]+=10;
    }  
    for(int j=0;j<4;j++){
    printf("%d\n",arr[j]);
    }
    return 0;
}