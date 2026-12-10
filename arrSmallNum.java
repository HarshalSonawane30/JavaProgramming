
import java.util.*;

public class arrSmallNum {

    public static void SmallNum(int[] nums, int n) {
            int small=nums[0];
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] <=small) {
                small=nums[i];
            }
        }

        System.out.println(small);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

       

        SmallNum(nums, n);
    }
}
