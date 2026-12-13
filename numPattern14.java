 /*
 123456
12345 
1234  
123   
12    
1     
 */
 import java.util.Scanner;
public class numPattern14{
    public static void main(){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();    
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i+j<=n+1){
                    System.out.print(j);

                }   
                else{
                    System.out.print(" ");

                }

            }
            System.out.println();
        }    
    }
}

