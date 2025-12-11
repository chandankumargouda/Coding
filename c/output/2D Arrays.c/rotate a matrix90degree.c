#include<stdio.h>
int main(){
    int r;
    printf("enter no. of rows");
    scanf("%d",&r);
    int arr[r][r];
    printf("Enter the no of elements of matrix\n");
    for(int i=0;i<=r-1;i++){
        for(int j=0;j<=r-1;j++){
            scanf("%d ",&arr[i][j]);
        }
    }
    for(int i=0;i<=r-1;i++){
        for(int j=0;j<=r-1;j++){
            int temp=arr[i][j];
            arr[i][j]=arr[j][i];
            arr[j][i]=temp;
        }
    }
    for(int i=0;i<=r-1;i++){
        for(int j=0;j<=r-1;j++){
            printf("%d ",arr[j][i]);
        }
        printf("\n");
    }
    for(int i=0;i<=r-1;i++){
        int j=0;
        int k=r-1;
        while(j<k){
        int temp=arr[i][j];
        arr[i][j]=arr[i][k];
        arr[i][k]=temp;
        j++;
        k--;
        }
    }
    for(int i=0;i<=r-1;i++){
        for(int j=0;j<=r-1;j++){
            printf("%d ",arr[i][j]);
        }
        printf("\n");
    }
    return 0;
}