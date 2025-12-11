#include<stdio.h>
#include<string.h>

typedef struct book{
char name[50];
 float price;
int noofpages ;
}book;
int main(){
    book arr[3];
   arr[0].price=345.80;
   arr[0].noofpages=123;
   strcpy(arr[0].name,"mathematics");
  
   arr[1].price=667.67;
   arr[1].noofpages=6547;
   strcpy(arr[1].name,"physics");
   
   arr[2].price=456.09;
   arr[2].noofpages=546;
   strcpy(arr[2].name,"chemistry");
   
   for(int i=0;i<3;i++){
    printf("%f \n",arr[i].price);
    printf("%d \n",arr[i].noofpages);
    printf("%s \n",arr[i].name);
   }
   return 0;
}