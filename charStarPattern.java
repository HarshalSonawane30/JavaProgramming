
import java.util.*;

public class charStarPattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

         
            for (int s = 1; s <= n - i; s++) {
                System.out.print("    ");
            }

            int num = i * (i + 1) / 2;

            for (int j = 1; j <= i; j++) {
                System.out.printf("%4d", num);
                num--;
            }

           
            num += 2;

            for (int j = 1; j < i; j++) {
                System.out.printf("%4d", num);
                num++;
            }

            System.out.println();
        }
    }
}
