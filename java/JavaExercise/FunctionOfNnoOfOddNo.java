import java.util.*;
public class FunctionOfNnoOfOddNo {
    public static void SumofOddNo(int n){
        int sum=0;
        for (int i=1;i<=n;i++){
        if(i%2!=0){
            sum=sum+i;
        }
        }
        System.out.println(sum); 
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        SumofOddNo(n);
    }
}