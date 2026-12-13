  import java.util.*;


public class PrimeNum {
    public static void  main(String []args){
        Scanner sc =new Scanner (System.in);
        int num =sc.nextInt();
       
            if(num %1==0 && num%num==0){
                System.out.println("NUmber is prime number");

            }
            else{
                System.out.println("Number is not Prime");
            }
            
        

    }
    
}

