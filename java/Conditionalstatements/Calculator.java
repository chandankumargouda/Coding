import java.util.*;
public class Calculator {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int variable=sc.nextInt();
    //     int sum=a+b;
    //     int diff=a-b;
    //     int mul=a*b;
    //     double div=a/b;
    //    double reminder=a%b;
        switch(variable){
    case 1:
    int sum=a+b;
    System.out.println(sum);
    break;
    case 2:
    int difference=a-b;
    System.out.println(difference);
    break;
    case 3:
    int mul=a*b;
    System.out.println(mul);
    break;
    case 4:
    float div=a/b;
    System.out.println(div);
    break;
    case 5:
    int reminder=a%b;
    System.out.println(reminder);
    break;
    default:
    System.out.println("Invalid input");
        }
    }
 return 0;
}
