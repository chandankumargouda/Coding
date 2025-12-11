public class recurtion1 {
    public static int calPower2(int x,int n){
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }
       if(n%2==0){
        return calpower2(x,n/2)*calpower2(x,n/2);
       }else{
        return calpower2(x,n/2)*calpower2(x,n/2)*x;
       }
    }
    public static void main(String[] args) {
      int x=2,n=5;
      int ans=calPower2(x,n);
      System.out.println(ans);  
    }
}
