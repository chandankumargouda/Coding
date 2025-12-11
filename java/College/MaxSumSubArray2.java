public class MaxSumSubArray2{
    public static void main(String[] args){
        //prefix method
        int arr[]={3,4,5,2,8};
        int prefix[]=new int[arr.length];
        prefix[0]=arr[0];
        for(int i=1;i<=arr.length-1;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }
        for(int i=0;i<=arr.length-1;i++){
            for(int j=i;j<=arr.length-1;j++){
        
               
             }
            System.out.println();
           }
    }
}