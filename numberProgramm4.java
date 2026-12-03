  import java.util.*;


public class numberProgramm4 {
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

