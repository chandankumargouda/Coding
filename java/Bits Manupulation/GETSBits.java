import java.util.*;
public class GETSBits {
    public static void main(String[] args) {
        //Scanner sc=new Scanner(System.in);
        int n=8;
        int pos=2;
        int bitMask=1<<pos;
        if((bitMask & n)==0){
        System.out.println("bit was zero");
        }else{
            System.out.println("bit was one");
        }
    }
}
