#include<stdio.h>
int fact( int x){
    int fact=1;
    for(int i=1;i<=x;i++){
       fact=fact*i;
    }
    return fact;
}
int com(int n,int r){
int com=fact(n)/(fact(r)*fact(n-r));
    return com;
    }
int main(){
   
    int n ;
    printf("Enter a number");
    scanf("%d",&n);
    for(int i=0;i<=n;i++){
        for(int j=0;j<=n-i;j++){
            printf(" ");
        }
    for(int k=0;k<=i;k++){
    int pst=com(i,k);
    printf("%d ",pst);
    }
    printf("\n");
    }
    return 0;
}