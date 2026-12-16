/*
654321
65432 
6543  
654   
65    
6     
 */
import java.util.*;

public class numPattern16 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            int num = n;

            for (int j = n; j >=i; j--) {

                System.out.print(j);
            }

            System.out.println();
        }
    }
}
