#include<stdio.h>
int fact( int x){
    int fact=1;
    for(int i=1;i<=x;i++){
       fact=fact*i;
    }
    return fact;
}
int main(){
   
    int a ;
    printf("Enter a number");
    scanf("%d",&a);
     int r;
    printf("Enter a number");
    scanf("%d",&r);
    //  int nfact=fact;
    //  int rfact=1;
    //  int nrfact=1;
    // for(int i=1;i<=a;i++){
    //     nfact=nfact*i;
    //  printf("nfact is: %d\n",nfact);
    // }
    // for(int j=1;j<=r;j++){
    //     rfact=rfact*j;
    //      printf("rfact is: %d\n",rfact);
    // }
    // for(int k=1;k<=(a-r);k++){
    //     nrfact=nrfact*k;
    //    printf("nrfact is: %d\n",nrfact);
    // }
    int com=fact(a)/(fact(r)*fact(a-r));
    printf("com is %d",com);
    return 0;
}