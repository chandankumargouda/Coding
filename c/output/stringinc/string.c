#include<stdio.h>
#include<string.h>
int main(){
    char arr[]="chandan kumar gouad";
    
    int i=0;
    while(arr[i]!='\0'){
        printf("%c ",arr[i]);
        i++;
    }
    // printf("%s",arr);
    // puts("chandan kumar gouda");
    return 0;
}