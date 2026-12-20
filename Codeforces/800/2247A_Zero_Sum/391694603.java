// Codeforces: https://codeforces.com/contest/2247/A
// Problem: Zero Sum
// Submission: https://codeforces.com/contest/2247/submission/391694603
// Language: Java 21
// Submitted: 2026-09-22T17:26:36.000Z
// Rating: 800
import java.util.*;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-->0){
            int n = sc.nextInt();
            int[] a = new int[n];

            for(int i = 0;i<n;i++){
                a[i] = sc.nextInt();
            }

            int zero = 0;
            int one = 0;

            for(int i = 0;i<n;i++){
                if(a[i]==1){
                    one++;
                }
                else{
                    zero++;
                }
            }

            if(n%2==1){
                System.out.println("NO");
            }
            else{
                if(zero%2 == (n/2)%2){
                    System.out.println("YES");
                }
                else{
                    System.out.println("NO");
                }
            }
        }
    }
}
