#include<stdio.h>
#include<math.h>
 int power (int n,int b){
    if(b==0) return 1;
    return n*pow(n,b-1);
}
 int main(){
    int n,b;
    printf("enter two number");
    scanf("%d%d",&n,&b);
   printf("power is %d", power(n,b));
    return 0;
}