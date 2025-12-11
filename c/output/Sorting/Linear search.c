#include<stdio.h>
int main(){
    int n=6,item=69,loc=-1;
    int arr[6]={29,75,69,22,2,95};
    for(int i=0;i<n;i++){
        if(arr[i]==item){
            loc=i;
        }
    }
    printf("%d",loc);
    return 0;
}