import java.util.*;

public class StrongNumber {
    public static void StrongNumber(int m) {
        int sum=0;
        int temp=m;
        while (m>0) {
           int  fact=1;
            int lastDigit=m%10;
            for (int i=1;i<=lastDigit;i++){
            fact=fact*i;
        }
         System.out.println("Factorial :"+fact);
         sum=sum+fact;
             m=m/10;
        }
        if (sum==temp){
            System.out.println("Strong num");
        }
        else{
            System.out.println("not Strong num");
        }
       
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      
        int m=sc.nextInt();
        StrongNumber(m);
       
    }
}
