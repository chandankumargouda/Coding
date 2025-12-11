#include<stdio.h>
#include<string.h>
int main(){
    char str[]="chandan kumar gouda";
    char* ptr=str;
    ptr="deepak kumar gouda";
    printf("%s",ptr);
    return 0;
}
//in normal string we can change one character
 //at a time. But with help pointer we can change 
 //entire string at a time...