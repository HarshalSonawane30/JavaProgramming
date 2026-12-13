
/*A Sunny Number is a number whose next number is a perfect square.

In simple words:

If n + 1 is a perfect square, then n is called a Sunny Number. */
import java.util.*;

public class SunnyNum {
    public static void SunnyNumb(int num){
         boolean isSunnyNum=false;

        for (int i=1;i<num+1;i++){
            if(i*i==num+1){
                isSunnyNum=true;
                System.out.println("Sunny number");
                break;
        
            }
        }
         
        if(!isSunnyNum){
            System.out.println("Not Sunny Number");
        }
      
    }
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        int num=sc.nextInt();

        SunnyNumb(num);
       
        }

    }

