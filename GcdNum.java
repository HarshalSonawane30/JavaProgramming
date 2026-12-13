/*GCD (Greatest Common Divisor) is the largest number that divides two or more numbers completely without leaving a remainder.

It is also called HCF (Highest Common Factor). */

import java.util.*;
public class GcdNum {
    public static int getGcd(int n ,int m ) {
        int Gcd = 0;
       int  min=n>m?n:m;
        for (int i = 1; i < min; i++) {
            if (n % i == 0 && m%i==0) {
                 Gcd= i;
            }
        }
        return  Gcd;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int m= sc.nextInt();
        System.out.println( getGcd(n,m));
    }
}

