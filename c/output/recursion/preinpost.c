#include<stdio.h>
 void preinpost(int n){
    if(n==0) return ;
    printf("pre is %d\n",n);
    preinpost(n-1);
     printf("In is %d\n",n);
     preinpost(n-1);
      printf("post is %d\n",n);
    return ;
}
 int main(){
    int n;
    printf("enter a number");
    scanf("%d",&n);
   preinpost(n);
    return 0;
}