import java.util.*;
public class Multiplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 1st row");
     int n1=sc.nextInt();
     System.out.println("Enter the 1st column");
     int m1=sc.nextInt();
     System.out.println("Enter the elements for 1st matrix");
     int mat1[][]=new int[n1][m1];
     for(int i=0;i<n1;i++){
        for(int j=0;j<m1;j++){
            mat1[i][j]=sc.nextInt();
        }
     } 
     System.out.println("Enter the 2nd row");
     int n2=sc.nextInt();
     System.out.println("Enter the 2nd column");
     int m2=sc.nextInt();
     System.out.println("Enter the elements of 2nd matrix");
     int mat2[][]=new int[n2][m2];
     for(int i=0;i<n2;i++){
        for(int j=0;j<m2;j++){
            mat2[i][j]=sc.nextInt();
        }
     } 
     if(m1!=n2){
        System.out.println("Matrix can not Multiply");
     }
     int res[][]=new int[n1][m2];
     for(int i=0;i<n1;i++){
        for(int j=0;j<m2;j++){
            res[i][j]=0;
            for(int k=0;k<m1;k++){
                res[i][j]+=mat1[i][k]*mat2[k][j];
            }
        }
     }
     System.out.println("The Resultant Matrix is:");
     for(int i=0;i<n1;i++){
        for(int j=0;j<m2;j++){
     System.out.println(res[i][j] +"");
        }
        System.out.println("");
     }
     sc.close();
    }
}
