 /*
 111111
22222 
3333  
444   
55    
6     

 */
 import java.util.Scanner;
public class numPattern13{
    public static void main(){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();    
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i+j<=n+1){
                    System.out.print(i);

                }   
                else{
                    System.out.print(" ");

                }

            }
            System.out.println();
        }    
    }
}


