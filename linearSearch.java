
import java.util.*;

public class linearSearch {

    public static void linearSearch(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == target) {
                System.out.println("Number is present at index: " + i);
                return;
            }
        }

        System.out.println("Not present in the array");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        linearSearch(nums, target);
    }
}
