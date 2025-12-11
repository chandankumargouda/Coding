#include<stdio.h>
int main(){
    int arr[10]={23,9,1,5,2,3,4,10,8,7};
     for(int k=0;k<10;k++){
               printf("%d ",arr[k]);
}
printf("\n");
    for(int i=0;i<10;i++){
      for(int j=0;j<9;j++){
         if(arr[j]<arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            } 
        }
    }
     for(int k=0;k<10;k++){
               printf("%d ",arr[k]);
}
printf("\n");
    return 0;
}