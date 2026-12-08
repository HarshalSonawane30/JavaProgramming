
import java.util.*;

public class Automorphic {

    public static boolean automorphic(int n) {
        int sqr = n * n;
        while (n > 0) {
            int ld = n % 10;
            int ld1 = sqr % 10;
            if (ld == ld1) {
                n = n / 10;
                sqr = sqr / 10;
            } else {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (automorphic(n)) {
            System.out.println("Automorphic Number");
        } else {
            System.out.println("Not Automorphic Number");
        }
    }
}
