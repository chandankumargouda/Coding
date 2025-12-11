#include<stdio.h>
int add(int a,int b){
    return a+b;
    // printf("sum is %d",sum);
    // return ;
}
int main(){
    int a,b;
    printf("Enter two numbers");
    scanf("%d%d",&a,&b);
    int sum= add(a,b);
     printf("sum is %d",sum);
    return 0;
}