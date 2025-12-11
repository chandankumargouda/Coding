import java.util.*;
public class FunctionOfGreaterNo {
    public static void GreaterNo(int a,int b){
        if(a>b) System.out.println(a +": is greater number");
        else System.out.println(b+": is Greater Number");
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        GreaterNo(a,b);
    }
}
