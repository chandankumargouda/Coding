#include<stdio.h>
#include<string.h>
typedef struct student1{
   char name;
 int roll;
    float cgpa;
}student1;

int main(){
   student1 student;
  strcpy(student.name,"chandan");
   student.roll=234;
  student.cgpa=7.9;
   printf("%c ,%d ,%f", student.name,student.roll,student.cgpa);
    return 0;
}
