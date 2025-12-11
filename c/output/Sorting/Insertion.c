#include<stdio.h>
int main(){
    int n=5,item=13,pos=3;
   int arr[5]={10,11,12,14,15};
for(int i=n;i>pos;i--){
    int temp=arr[i];
    arr[i]=arr[i-1];
    arr[i-1]=temp;
}
 arr[pos]=item;
 n=n+1;
 printf("%d \n",n);
 for(int i=0;i<n;i++){
 printf("%d ",arr[i]);
}
    return 0;
}