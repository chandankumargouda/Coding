import java.util.*;
public class Fibonacci {
    public static void CalculateFibonacci(int n){
        int fibonacci=1;
        int a=0,b=1,c;
        for(int i=1;i<=n;i++){
        System.out.println(a);
        c=a+b;
        a=b;
        b=c;

        }
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        CalculateFibonacci(n);
    }
}
