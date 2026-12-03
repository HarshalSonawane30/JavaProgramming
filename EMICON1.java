import java.util.*;

public class EMICON1 {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int  num =1;
        for (int i=1;i<=n;i++){

            for (int j=1;j<=n;j++){
                if( i==1 || j==n||j==1 ||i==n ){ 
                    System.out.print("* ");

                }
                else{
                    System.out.print(i+j-3+" ");
                }
                

            }
            
            System.out.println();
        }
    }
}
