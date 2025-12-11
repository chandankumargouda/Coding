import Calculator.Addition;
import Calculator.Substraction;
import Calculator.Multiplication;

public class Main {
    public static void main(String[] args){
    Addition add1=new Addition();
    Substraction sub1=new Substraction();
    Multiplication mul1=new Multiplication();
    int a=20,b=10;
    System.out.println(add1.add(a,b));
    System.out.println(sub1.sub(a,b));
    System.out.println(mul1.mul(a,b));
}
}
