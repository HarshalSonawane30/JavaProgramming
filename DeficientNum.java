/*A number is called a Deficient Number when the sum of all its proper divisors is less than the original number.

Proper divisors are numbers that divide the given number completely, excluding the number itself. */
import java.util.*;

public class DeficientNum {

    public static boolean getNumber(int n) {
        int sum = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                sum = sum + i;
            }
        }
        if (sum < n) {
             return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        // if (getNumber(n)) {
        //     System.out.println("Deficient Number");
        // } else {
        //     System.out.println("Not a Deficient Number");
        // }

        System.out.println( getNumber(n));
    }
}
