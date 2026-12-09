import java.util.*;
public class Buzz{
    public static void isBuzz(int num) {
        if(num%7==0 ||num%10==7 ){
            System.out.println("Buzz");
        }
        else{
            System.out.println("Not buzz");
        } 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        isBuzz(num);
    }
}
