import  java.util.*;


public class FibbonacciNumber {
public static  void FibbonacciNum(int num){
    int a=0;
    int b=1;
   
    for(int i =1;i<=num;i++){
        System.out.println(a);
         int c = a + b;
            a = b;
            b = c;
    }

}
public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int num=sc.nextInt();

    FibbonacciNum(num);
}            
}
