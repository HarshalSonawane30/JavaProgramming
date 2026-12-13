/*A Strong Number is a number whose sum of the factorials of its digits is equal to the original number.

Example: 145

Digits: 1, 4, 5
- \(1! = 1\)
- \(4! = 4 \times 3 \times 2 \times 1 = 24\)
- \(5! = 5 \times 4 \times 3 \times 2 \times 1 = 120\)
Sum = 1 + 24 + 120 = 145 */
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
