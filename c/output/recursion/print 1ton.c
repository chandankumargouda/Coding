// #include<stdio.h>
//  int increasing(int x,int n){
//     if(x>n) return  ;
//     printf("%d\n",x);
//     increasing(x+1,n);
// }
//  int main(){
//     int n;
//     printf("enter a number");
//     scanf("%d",&n);
//     increasing(1,n);
//     return 0;
// }
#include<stdio.h>
 int decreasing(int n){
    if(n==0) return ;
     printf("%d\n",n);
    decreasing(n-1);
     printf("%d\n",n);
}
 int main(){
    int n;
    printf("enter a number");
    scanf("%d",&n);
    decreasing(n);
    return 0;
}