#include<stdio.h>
 int fibonacci(int n){
    if(n==2||n==1) return 1;
    return fibonacci(n-1)+fibonacci(n-1);
}
 int main(){
    int n;
    printf("enter a number");
    scanf("%d",&n);
   printf("fibonacci is %d",fibonacci(n));
    return 0;
}