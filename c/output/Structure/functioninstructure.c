#include<stdio.h>
typedef struct pokemon{
        int hp;
        int speed;
        int attack;
    }pokemon;
    void fun(pokemon pikachu){
        pikachu.hp=200;
        pikachu.speed=100;
        pikachu.attack=60;
        return;
    }
    int main(){
        pokemon pikachu;
        pikachu.hp=210;
        pikachu.speed=103;
        pikachu.attack=69;
        fun(pikachu);
        printf("%d\n",pikachu.hp);
         printf("%d\n",pikachu.speed);
          printf("%d\n",pikachu.attack);
        return 0;
    }//structure is paas by value