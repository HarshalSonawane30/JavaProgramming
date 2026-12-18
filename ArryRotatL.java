import java.util.Arrays;

class ArryRotatL{
    public static void main(String[]args){
        int []nums={10,20,30,40};
        int temp=nums[0];
        for (int i=1;i<nums.length;i++){
            nums[i-1]=nums[i];
        }

        nums[nums.length-1]=temp;
        System.out.println(Arrays.toString(nums));
    }
} 
