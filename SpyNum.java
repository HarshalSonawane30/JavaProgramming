/*A Spy Number is a number in which the sum of its digits is equal to the product of its digits.

Example: 1124

Sum of digits:
\[
1+1+2+4=8
\]

Product of digits:
\[
1\times1\times2\times4=8
\] */
import java.util.*;


public class SpyNum {
    public static void  main(String []args){
        Scanner sc =new Scanner (System.in);
        int n =sc.nextInt();
        int product=1;
        int sum=0;


        while (n>0){
           int digit=n%10;
            product=digit*product;
            sum=digit+sum;
            n=n/10;

        }
        if(sum==product){
            System.out.println("The number is spy number");
        }
        else{
            System.out.println("the number is not a spy number");
        }

      

    }
    
}

