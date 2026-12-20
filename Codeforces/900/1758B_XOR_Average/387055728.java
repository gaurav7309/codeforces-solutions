// Codeforces: https://codeforces.com/contest/1758/B
// Problem: XOR = Average
// Submission: https://codeforces.com/contest/1758/submission/387055728
// Language: Java 21
// Submitted: 2026-08-14T16:22:39.000Z
// Rating: 900
import java.util.*;

public class Main{
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
        int n = sc.nextInt();
        if(n%2!=0) {
            for (int i = 0; i < n; i++) {
                System.out.println(1);
            }
        }
          else{
            System.out.println(1);
            for(int i = 0;i<n-2;i++){
                System.out.println(2);
            }
            System.out.println(3);
            }
        }
    }
}
