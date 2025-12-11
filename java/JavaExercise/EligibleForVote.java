import java.util.*;
public class EligibleForVote {
    public static void EligibleForVote(int age){
        if(age>=18) System.out.println("Eligible For Vote");
        else System.out.println("Not Eligible For Vote");
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        EligibleForVote(age);
    }
}
