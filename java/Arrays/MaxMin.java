import java.util.*;
public class MaxMin {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int number[]={12,65,3,4,5};
        int max=number[0];
        for(int i=0;i<=5;i++){
            if(number[i]>max){
                max=number[i];
                System.out.println(max);
            }
        }
    }
}
