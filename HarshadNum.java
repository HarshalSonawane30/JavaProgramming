/*A Harshad Number is a number that is completely divisible by the sum of its digits.

It is also called a Niven Number.

Formula:
\[
n \% \text{Sum of digits} = 0
\] */
import java.util.*;

public class HarshadNum {

    public static void harshadNum(int num) {

        int sum = 0;
        int temp = num;

        while (temp > 0) {
            int ld = temp % 10;
            sum = sum + ld;
            temp = temp / 10;
        }

        if (num % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        harshadNum(num);
    }
}
