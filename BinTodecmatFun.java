import java.util.*;

public class BinTodecmatFun {

    public static void binDecNum(int num) {

        int decimal = 0;
        int pow = 0;

        while (num > 0) {

            int rem = num % 10;

            decimal = decimal + rem * (int)Math.pow(2, pow);

            pow++;

            num = num / 10;
        }

        System.out.println(decimal);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();

        binDecNum(num);
    }
}