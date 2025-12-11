#include<stdio.h> 
#include<limits.h>
int main(){
    int arr[10]={23,9,1,5,2,3,4,10,8,7};
    int n=10;
    printf("unsorted array is:");
     for(int k=0;k<10;k++){
               printf("%d ",arr[k]);
}
printf("\n");
for(int i=0;i<n-1;i++){//n-1 passes
 int min=INT_MAX;
int minidx= -1;
for(int j=i;j<=n-1;j++){
    if(min>arr[j]){
        min=arr[j];
        minidx=j;
    }
}
//swap the min and first element of unsorted part
//swap minidx and i
    int temp=arr[minidx];
    arr[minidx]=arr[i];
    arr[i]=temp;
}
 printf("sorted array is:");
for(int k=0;k<n;k++){
 printf("%d ",arr[k]);
}
return 0;
}