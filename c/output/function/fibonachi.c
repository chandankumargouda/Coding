#include<stdio.h>
 int fibonacci(int n){
    int a=0,b=1,c;
    printf("first %d fibonacci numbers\n",n);
    for(int i=0;i<=n;i++){
        printf("%d\n",a);
        c=a+b;
        a=b;
        b=c;
    } 
}
 int main(){
    int n;
    printf("enter a number");
    scanf("%d",&n);
    fibonacci(n);
    return 0;
}