  import java.util.*;


public class numberProgramm6 {
    public static void  main(String []args){
        Scanner sc =new Scanner (System.in);
        int num =sc.nextInt();
        int count=0;
       for(int i=1;i<=num;i++){
        if(num%i == 0){
            count++;
            System.out.println(i);
        }
       }

       System.out.println("------------------------------");
       System.out.println(count);
    }
    
}

