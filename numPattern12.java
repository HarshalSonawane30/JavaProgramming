 /*
      1
    22
   333
  4444
 55555
666666
 */
 import java.util.Scanner;
public class numPattern12{
    public static void main(){
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();    
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(i+j>=n+1){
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

