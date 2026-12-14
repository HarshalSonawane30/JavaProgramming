import java.util.*;
public class BinTodec {
    public static void decToBin(int nums) {
        int DecNum = 0;
        int power = 1;
        while (nums > 0) {
            int ld = nums % 10;
            DecNum = DecNum + ld * power;
            power = power * 2;
            nums = nums / 10;
        }
        System.out.println(DecNum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nums = sc.nextInt();
     decToBin(nums);
    }
}
