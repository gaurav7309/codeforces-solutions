// Codeforces: https://codeforces.com/contest/1352/A
// Problem: Sum of Round Numbers
// Submission: https://codeforces.com/contest/1352/submission/401008547
// Language: Java 21
// Submitted: 2026-12-05T16:47:56.000Z
// Rating: 800




import java.util.*;
import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc  = new Scanner(System.in);
      int t = sc.nextInt();

       while(t-->0) {
           ArrayList<Integer> ans = new ArrayList<>();
           int n = sc.nextInt();
           String s = Integer.toString(n);
           int use = 0;
           for (int i = s.length() - 1; i >= 0; i--) {
               if ((s.charAt(i) - '0') != 0) {
                   int memp = s.charAt(i) - '0';
//                if(use!=0){
                   int mep = memp * (int) Math.pow(10, use);
                   ans.add(mep);
               }
               use++;
           }

           System.out.println(ans.size());
           for (int i = 0; i < ans.size(); i++) {
               System.out.print(ans.get(i) + " ");

           }
           System.out.println();
       }
    }
}
