import java.util.*;
public class Factorial{
    // public static void Factorial(int n) {
    //     int  fact=1;
    //     for (int i=1;i<=n;i++){
    //         fact=fact*i;
    //     }
    //     System.out.println("Factorial :"+fact);   
    // }
      public static void FactorialLast(int m) {
        while (m>0) {
           int  fact=1;
            int lastDigit=m%10;
            for (int i=1;i<=lastDigit;i++){
            fact=fact*i;
        }
         System.out.println("Factorial :"+fact);
             m=m/10;
        }
       
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        int m=sc.nextInt();
        // Factorial(n);
        FactorialLast(m);
    }
}
