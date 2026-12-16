import java.util.*;
public class MajorityElement {
    public static int MajorityElement(int []nums){
        int candidate=0;
        int count=0;
        for (int i=0;i<nums.length;i++){
            if(candidate==0){
                candidate=nums[i];
            }
            if(candidate==nums[i]){
                count++;
            }
            else{
                count--;
            }
        }
        System.out.println(candidate);
        return candidate;
    }
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []nums=new int[n];
        for (int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        MajorityElement(nums);
    }
}
