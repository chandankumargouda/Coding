#include<stdio.h>
void printamit(){
    printf("good morning amit\n");
    return;
}
void printchandu(){
    printf("good morning chandu\n");
    printamit();
    return;
}
void printgood(){
    printf("good morning\n");
    printchandu();
    return;
}

int main(){
    printgood();
    return 0;
}
