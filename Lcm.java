/*LCM is the smallest positive number that is exactly divisible by two or more given numbers. */

import java.util.*;
public class Lcm {
    public static int getLcm(int n, int m) {
        int gcd = 0;
        int min = n < m ? n : m;
        for (int i = 1; i <= min; i++) {
            if (n % i == 0 && m % i == 0) {
                gcd = i;
            }
        } 
        int lcm = (n * m) / gcd;
        return lcm;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        System.out.println("LCM = " + getLcm(n, m));
    }
}
