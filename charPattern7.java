// A 
// 2 3 
// * * * 
// @ @ @ @ 
// * * * *
import java.util.*;
public class charPattern7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i = 1; i <= n; i++) {

            int cols = (i <= 4) ? i : 8 - i;

            for (int j = 1; j <= cols; j++) {

                switch (i) {
                    case 1:
                        System.out.print("A ");
                        break;

                    case 2:
                        System.out.print(j + 1 + " ");
                        break;

                    case 3:
                    case 5:
                        System.out.print("* ");
                        break;

                    case 4:
                        System.out.print("@ ");
                        break;

                    case 6:
                        System.out.print(13 + j + " ");
                        break;

                    case 7:
                        System.out.print("P ");
                        break;
                }
            }

            System.out.println();
        }
    }
}




// import java.util.*;

// public class CharPattern7 {

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();

//         for (int i = 1; i <= n; i++) {

//             int cols = (i <= (n + 1) / 2) ? i : n - i + 1;

//             for (int j = 1; j <= cols; j++) {

//                 if (i == 1) {
//                     System.out.print("A ");
//                 }
//                 else if (i == 2) {
//                     System.out.print((j + 1) + " ");
//                 }
//                 else if (i == 3 || i == 5) {
//                     System.out.print("* ");
//                 }
//                 else if (i == 4) {
//                     System.out.print("@ ");
//                 }
//                 else if (i == 6) {
//                     System.out.print((13 + j) + " ");
//                 }
//                 else if (i == 7) {
//                     System.out.print("P ");
//                 }
//             }

//             System.out.println();
//         }
//     }
// }