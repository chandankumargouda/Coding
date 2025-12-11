import java.util.*;
public class Factorial {
    public static void CalculateFactorial(int a){
        int factorial=1;
        for(int i=1;i<=a;i++){
        factorial=factorial*i;
        }
        System.out.println(factorial);
        
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        CalculateFactorial(a);
    }
}
