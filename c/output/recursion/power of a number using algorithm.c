#include<stdio.h>
#include<math.h>
 int power (int n,int b){
    if(b==1) return n;
    if(b%2==0)
    return pow(n,b/2)*pow(n,b/2);
    else 
    return pow(n,b/2)*pow(n,b/2)*n;
}
 int main(){
    int n,b;
    printf("enter two number");
    scanf("%d%d",&n,&b);
   printf("power is %d", power(n,b));
    return 0;
 }