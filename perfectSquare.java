/*
A Perfect Square is a number that can be expressed as the product of an integer multiplied by itself.

Examples:
- 4 = 2 × 2
- 9 = 3 × 3
- 16 = 4 × 4
- 25 = 5 × 5
- 36 = 6 × 6
*/

import java.util.*;

public class perfectSquare {
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        int num=sc.nextInt();
        boolean isPerfectSquare=false;
        for (int i=1;i<num;i++){
            if(i*i==num){
                isPerfectSquare=true;
                System.out.println("Perfect square");
                break;
        
            }
        }
         
        if(!isPerfectSquare){
            System.out.println("Not perfect square");
        }
        }

    }

