import java.util.*;
public class SearchTargetElement {
    public static int  solution(int[]nums,int target){
        
        for (int i=0;i<nums.length;i++){
            if(nums[i]==target){
                return i;
            }

        }
        return -1;
    }
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[]nums=new int[n];
        for (int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        
    }
}
