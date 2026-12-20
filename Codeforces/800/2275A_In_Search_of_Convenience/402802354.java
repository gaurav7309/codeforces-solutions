// Codeforces: https://codeforces.com/contest/2275/A
// Problem: In Search of Convenience
// Submission: https://codeforces.com/contest/2275/submission/402802354
// Language: Java 21
// Submitted: 2026-12-19T10:50:11.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
     public static void main(String[] args) {
             Scanner sc = new Scanner(System.in);


             int t = sc.nextInt();
            while(t-->0){
              int x0 = sc.nextInt();
              int y0 = sc.nextInt();
              int R = sc.nextInt();
              // then finding the falue of the two point so we have to considered that the first value as the any of the one and the  second point condider as the fomr of the that point + the R then we cal easily find out the falue of the 2 point the first on is become the same as the one x0 or thr y0 and the other can become the that point of additonal r
                System.out.println((x0+R)+" "+y0);


            }

             sc.close();
         }
}
