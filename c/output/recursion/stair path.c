#include<stdio.h>
 int stair(int n){
    if(n==1) return 1;
    else if(n==2) return 2;
    else if(n==3) return 4;
    else
    return stair(n-1)+stair(n-2)+stair(n-3);
}
 int main(){
    int n;
    printf("enter a number");
    scanf("%d",&n);
   printf("no of ways  is %d",stair(n));
    return 0;
}