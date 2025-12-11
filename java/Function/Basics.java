 import java.util.*;
 public class Basics {
    public static void MyName(String name){
        System.out.println(name);
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        MyName(name);
    }
    
}
