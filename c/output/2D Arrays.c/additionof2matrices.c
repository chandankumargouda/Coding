#include<stdio.h>
int main(){
     int arr[2][4]={{1,2,3,4},{1,2,3,4}};
     int brr[2][4]={{1,2,3,4},{1,2,3,4}};
     int res[2][4];
      for(int i=0;i<2;i++){
        for(int j=0;j<4;j++){
           res[i][j]=arr[i][j]+brr[i][j];
        }
      }
    for(int i=0;i<2;i++){
        for(int j=0;j<4;j++){
          // res[2][2]=arr[i][j]+brr[i][j];
           printf("%d ",res[i][j]);
        }
        printf("\n");
    }
    return 0;
}