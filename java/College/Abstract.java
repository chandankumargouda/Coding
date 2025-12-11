abstract class Animal{
    abstract void makesound();
    void eat(){
        System.out.println("Animals eats");
    }
}
class Dog extends Animal{
    void makesound(){
        System.out.println("Dogs Barks");
    }
}
class Cat extends Animal{
    void makesound(){
        System.out.println("Cats Meow");
    }
}
public class Abstract {
    public static void main(String[] args){
        Dog obj1=new Dog();
        Cat obj2=new Cat();
        obj1.eat();
        obj1.makesound();
        obj2.eat();
        obj2.makesound();
    }
}
