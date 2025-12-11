import java.util.*;
public class ArrayofString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        String name1[]= new String[size];
        int totallength=0;
        for(int i=0;i<size;i++){
            name1[i]=sc.next();
            totallength+=name1[i].length();
        }
        System.out.println(totallength);
    }
}
