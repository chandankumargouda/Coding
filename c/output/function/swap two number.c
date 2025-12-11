#include<stdio.h>
void swap(char *x,char *y){
int temp=*x;
*x=*y;
*y=temp;
}
int main(){
    int a,b;
    printf("Enter two numbers");
    scanf("%d%d",&a,&b);
    swap(&a,&b);
    // a=a+b;
    // b=a-b;//without using third variable.....
    // a=a-b;
     printf("after swaping a= %d,b=%d",a,b);
    return 0;
}