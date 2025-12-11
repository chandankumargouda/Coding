import java.util.*;
public class MaxSumSubArray{
    public static void main(String[] args){
        //Scanner sc=new Scanner(System.in);
       int arr[]={1,4,7,10};
       int sum=0;
       int maxSum=0;
       for(int i=0;i<=arr.length-1;i++){
        for(int j=i;j<=arr.length-1;j++){
         for(int k=i;k<=j;k++){ 
            System.out.print(arr[k]+" ");
            sum+=arr[k];
           }
           System.out.println();
           if(maxSum<sum){
            maxSum=sum;
           }
           sum=0;
         }
        System.out.println();
       }
       System.out.println(maxSum);
    }
}
