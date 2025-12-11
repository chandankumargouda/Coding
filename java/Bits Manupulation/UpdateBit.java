import java.util.*;
public class UpdateBit {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int operation=sc.nextInt();
    int n=5;
    int pos=1;
    int bitMask=1<<pos;
    if(operation==0){
        int newNumber=bitMask|n;
        System.out.println(newNumber);
    }else if(operation==1){
        int notBitMask=~(bitMask);
        int newNumber=notBitMask&n;
        System.out.println(newNumber);
    }else{
        System.out.println("Enter either 1 or 0:");
    }
}    
}
