import java.util.*;
public class DecTObin {
    public static void  decToBin(int nums){
        int binNum=0;
        int place=1;
            while(nums>0){
                int rem=nums%2;
                binNum=binNum+rem*place;
                place=place*10;
                nums=nums/2;
            }
            System.out.println(binNum);
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int nums=sc.nextInt();
        decToBin(nums);
    }
}

