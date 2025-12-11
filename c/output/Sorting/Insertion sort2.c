#include<stdio.h>
void array(int arr[], int n){
    for(int i=0;i<n;i++){
        printf("%d ",arr[i]);
    }
    printf("\n");
}
void insertionsort(int arr[],int n){
     for(int i=1;i<n;i++){
        int key=arr[i];
        int j=i-1;
         while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
}
int main(){
    int n=6;
    int arr[]={23,6,98,54,32,9};
    array(arr,n);
    insertionsort(arr,n);
    array(arr,n);
    return 0;
}