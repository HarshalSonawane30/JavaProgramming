import java.util.*;
public class moveZeroesEnd1 {
    public static void getZeroEnd(int []nums)
    {
        int k=0;
        int[] temp=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                temp[k]=nums[i];
                k++;
            }

        }

        for(int i=0;i<temp.length;i++){
            nums[i]=temp[i];

        }
        for(int i=k;i<nums.length;i++){
            nums[i]=0;
        }
        System.out.println(Arrays.toString(nums));
        
    }
    public static void main (String []args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int[]nums=new int[n];
        for (int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        getZeroEnd(nums);
    }
}
