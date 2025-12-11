#include<stdio.h>
#include<string.h>

struct book{
char name[50];
 float price;
int noofpages ;
}a,b,c,d;
int main(){
   a.price=345.80;
   a.noofpages=123;
   strcpy(a.name,"mathematics");
   printf("%f ,%d ,%s \n",a.price,a.noofpages,a.name);
   b.price=667.67;
   b.noofpages=6547;
   strcpy(b.name,"physics");
   printf("%f ,%d ,%s \n",b.price,b.noofpages,b.name);
   c.price=456.09;
   c.noofpages=546;
   strcpy(c.name,"chemistry");
   printf("%f ,%d ,%s \n",c.price,c.noofpages,c.name);
   d=a;
   d.price=945.98;
   printf("%f %d %s \n",d.price,d.noofpages,d.name);
   return 0;
}