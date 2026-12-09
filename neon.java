import java.util.Scanner;

public class neon{

    public static void isHappy(int num) {

        while (num != 1 && num!=4
            
        ) {
            int sum = 0;

            while (num > 0) {
                int ld = num % 10;
                int sq = ld * ld;

                sum = sum + sq;
                num = num / 10;
                
            }

            num = sum;
        }
        if (num==1) {
            System.out.println("Happy Number");
        } else {
            System.out.println("Not a Happy Number");
        }

       
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num = sc.nextInt();
        isHappy(num);
        
    }
}