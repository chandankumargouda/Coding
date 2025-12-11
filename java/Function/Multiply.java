import java.util.*;
public class Multiply {
    public static void CalculateMultiply(int a, int b){
        int multiply=a*b;
        System.out.println(multiply);
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        CalculateMultiply(a,b);
    }
}
