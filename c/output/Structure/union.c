#include<stdio.h>
typedef union pokemon{
        int hp;
        int speed;
        int attack;
    }pokemon;
    int main(){
        pokemon pikachu;
        pikachu.hp=210;
        pikachu.speed=103;
        pikachu.attack=69;
        pokemon* x=&pikachu;
        printf("%d\n",pikachu.hp);
        printf("%d\n",pikachu.speed);
          printf("%d\n",pikachu.attack);
        return 0;
    }