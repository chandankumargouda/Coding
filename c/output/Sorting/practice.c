#include<stdio.h>
#include<limits.h>
int main(){
    int arr[7]={12,23,34,43,2,1,3};
    int n=7;
    for(int p=0;p<n;p++){
        printf("%d ",arr[p]);
    }
    printf("\n");
    for(int i=0;i<n-1;i++){
        int min=INT_MAX;
        int mididx=-1;
         for(int j=i;j<=n-1;j++){
        if(min>arr[j]){
           min=arr[j];
           mididx=j;
        }
    }
     int temp=arr[mididx];
           arr[mididx]=arr[i];
           arr[i]=temp;
    }
    for(int k=0;k<n;k++){
        printf("%d ",arr[k]);
    }
return 0;
}