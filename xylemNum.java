import java.util.*;
public class xylemNum{
    public static void xylemNum(int n) {
        int outSum=n%10;
        n=n/10;
        int innSum=0;
        while (n>10){
                int ld =n%10;
                innSum=innSum+ld;
                n=n/10;
        }
          outSum=outSum+n;
        if(outSum==innSum){
            System.out.println("xylemn num");
        }
        else{
            
             System.out.println("not xylemn num");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        xylemNum(n);
    }
}
