//bubble sort
#include<stdio.h>
#include<string.h>
int main(){
    int arr[10]={23,9,1,5,2,3,4,10,8,7};
     for(int k=0;k<10;k++){
               printf("%d ",arr[k]);
}
printf("\n");
    for(int i=0;i<9;i++){
       // bool flag = false;//arrray is not sorted yet
        for(int j=0;j<9-i;j++){
         if(arr[j]>arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
               // flag=false;
            }
            //if(flag==true) break; 
        }
    }
     for(int k=0;k<10;k++){
               printf("%d ",arr[k]);
}
printf("\n");
    return 0;
}