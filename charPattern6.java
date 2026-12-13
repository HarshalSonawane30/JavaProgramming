//  A B C D E
//  6 7 8 9 10
//  K L M N O
//  16 17 18 19 20
//  U V W X Y

import java.util.*;

public class charPattern6{
    public static void charPattern1(int n){
          char ch='A';
          int num=1;
        for (int i=1;i<=n;i++){
          
            for(int j=1;j<=n;j++){
               
                
                if(i%2  !=0){
                    System.out.print(" "+ch);
       
                }
                else{
                     System.out.print(" "+
                     num);
               
                }
                 ch++;
                num++;
               
                
            }
            
            System.out.println();
            
        }
    }
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        charPattern1(n);
    }
}

