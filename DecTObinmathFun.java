import java.util.*;
public class DecTObinmathFun {
    public static void decToBin(int nums) {
        int binary = 0;
        int pow = 0;
        while (nums > 0) {
            int rem = nums % 2;
            binary = binary + rem * (int)Math.pow(10, pow);
            pow++;
            nums = nums / 2;        }
   System.out.println(binary);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nums = sc.nextInt();
        decToBin(nums);
    }
}