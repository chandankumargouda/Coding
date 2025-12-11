public class Factorial {
    public static int factorial(int n){
        if(n==1 || n==0){
            return 1;
        }else{
            int fact_nm1=factorial(n-1);
            int fact_n=n*fact_nm1;
            return fact_n;
        }
    }
    public static void main(String[] args) {
        int n=7;
        int res=factorial(n);
        System.out.println(res);
    }
}
