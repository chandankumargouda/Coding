import java.lang.*;
public class Exception {
    public static void main(String[] atgs){
        int a=10,b=0;
        int arr[]={1,2,3};
        String str=null;
        try{
            int c=a/b;
        System.out.println(c);
        System.out.println(arr[6]);
        System.out.println(str.length());
        }
        catch(ArithmeticException obj){
            System.out.println(obj);
        }
        catch(ArrayIndexOutOfBoundsException obj1){
            System.out.println(obj1);
        }
        catch(NullPointerException obj2){
            System.out.println(obj2);
        }
        int c1=a+b;
        System.out.println(c1);
        System.out.println("chandan");
    }
}
