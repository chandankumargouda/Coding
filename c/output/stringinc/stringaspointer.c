#include<stdio.h>
#include<string.h>
int main(){
    char str[]="chandan kumar gouda";
    char* ptr=str;
    int i=0;
    while(*ptr!='\0'){
        printf("%c ",*ptr);
        ptr++;
        i++;
    }
    // printf("%p\n",&str[0]);
    return 0;
}