/*A Duck Number is a number that contains at least one 0 (zero), but the number must not start with zero. */

import java.util.*;
public class DuckNum {
    public static void duckNum(int num) {
        int count = 0;
        while (num > 0) {
            int ld = num % 10;
            if (ld == 0) {
                count++;
            }
            num = num / 10;
        }
        if (count > 0) {
            System.out.println("Duck Number");
        } else {
            System.out.println("Not Duck Number");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        duckNum(num);
    }
}
