#include<stdio.h>
typedef struct pokemon{
        int hp;
        int speed;
        int attack;
    }pokemon;
    int main(){
        pokemon pikachu;
        pokemon* x=&pikachu;
        pikachu.hp=210;
        pikachu.speed=103;
        pikachu.attack=69;
        
        printf("%p\n",&pikachu.hp);
         printf("%p\n",&pikachu.speed);
          printf("%p\n",&pikachu.attack);
        return 0;
    }