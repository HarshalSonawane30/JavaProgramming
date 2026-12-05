  import java.util.*;
public class numberProgramm10 {
    public static int Palindrome(int n){
     int rev=0;
     int dup =n;
      while (n>0){
           int digit=n%10;
            rev=rev *10 +digit;
            n=n/10;
        }
        if(rev==dup){
            System.out.println("Palindrome"+dup);
        }
        else{
            System.out.println("Not palindrome");
        }
    return dup;
    }
   public static void  main(String []args){
        Scanner sc =new Scanner (System.in);
        int n =sc.nextInt();
        System.out.println(Palindrome(n))
}

}