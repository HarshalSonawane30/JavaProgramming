
import java.util.*;

public class ArmStrongNum {
    public static void CountDigit(int n) {
        int power = 0;
        int temp = n;
        int dup = n;
        int sum = 0;
        while (temp > 0) {
            power++;
            temp = temp / 10;
        }
        System.out.println("Digit Count: " + power);
        temp = n;
        while (temp > 0) {
            int ld = temp % 10;
            int result = 1;
            for (int i = 1; i <= power; i++) {
                result = result * ld;
            }
            sum = sum + result;
            temp = temp / 10;
        }
        System.out.println(sum);
        if (sum == dup) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong Number");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        CountDigit(n);
    }
}
