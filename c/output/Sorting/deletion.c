#include<stdio.h>
int main(){
    int n=5, pos=2, arr[5]={3,5,7,9,1};
    for(int i=pos;i<n-1;i++){
        int temp=arr[i];
        arr[i]=arr[i+1];
        arr[i+1]=temp;
    }
    n=n-1;
    printf("%d\n",n);
    for(int i=0;i<n;i++){
        printf("%d ",arr[i]);
    }
    return 0;
}