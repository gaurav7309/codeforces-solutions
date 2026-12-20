// Codeforces: https://codeforces.com/contest/2203/A
// Problem: Towers of Boxes
// Submission: https://codeforces.com/contest/2203/submission/389102353
// Language: Java 21
// Submitted: 2026-09-01T13:51:34.000Z
// Rating: 800

import java.util.*;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int t  = sc.nextInt();
       while(t-->0){
        int n = sc.nextInt();
        int m=  sc.nextInt();
        int d = sc.nextInt();
        int sum = 0;
        int c = 0;
        for(int i = 1;i<=n;i++){
            sum+=m;
            if(sum>d){
                sum = 0;
             c++;
            }

        }
        if(sum<=d && sum!=0){
            c++;
        }
           System.out.println(c);
       }
    }
}
