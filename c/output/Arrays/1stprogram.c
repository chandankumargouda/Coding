#include<stdio.h>
int main(){
    int array[5];
    for(int i=4;i>=0;i--){
        scanf("%d",&array[i]);
    }
    for(int j=0;j<=4;j++){
    printf("%d",array[j]);
    }
    return 0;
}