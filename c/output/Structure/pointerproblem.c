#include<stdio.h>
typedef int* pointer;
int main(){
    int x=5,y=7;
    pointer a=&x,b=&y;//absolutely right.
    printf("%p \n,%p \n",a,b);
    return 0;
}
#include<stdio.h>
int main(){
    int x=5,y=7;
    int* a=&x,b=&y;//int* x=&x and int b=&y..
    printf("%p \n,%p \n",a,b);//give warning
    return 0;
}