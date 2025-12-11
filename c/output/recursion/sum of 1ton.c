#include<stdio.h>
 int sum(int n){
    if(n==0) return ;
    return n+sum(n-1);
}
 int main(){
    int n;
    printf("enter a number");
    scanf("%d",&n);
   printf("sum is %d", sum(n));
    return 0;
}