#include<stdio.h>
#include<string.h>
int main(){
    typedef struct pokemon{
        int hp;
        int speed;
        int attack;
        char tier;
        char name[15];
    }pokemon;
    typedef struct legendarypokemon{
        pokemon normal;
        char ability[20];
    }legendarypokemon;
    typedef struct godpokemon{
        legendarypokemon legend;
        int specialattack;
    }godpokemon;
    godpokemon arceus;
    arceus.specialattack=300;
    strcpy(arceus.legend.ability,"turn into stone");
    arceus.legend.normal.hp=700;
    arceus.legend.normal.speed=400;
    arceus.legend.normal.attack=600;
    arceus.legend.normal.tier='A++';
    legendarypokemon zapdos;
    strcpy(zapdos.ability,"Thunder boult");
    zapdos.normal.hp=200;
    
    return 0;
}