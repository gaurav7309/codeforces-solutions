// Codeforces: https://codeforces.com/contest/443/A
// Problem: Anton and Letters
// Submission: https://codeforces.com/contest/443/submission/401565878
// Language: Java 21
// Submitted: 2026-12-10T12:42:56.000Z
// Rating: 800


import java.util.HashMap;
import java.util.*;

public class Main {
   public static void main(
           String[] args
   ) {
       Scanner sc  = new Scanner(System.in);
       String s = sc.nextLine();
       var set = new HashSet<Character>();
       int ans = 0;
       for(int i = 0;i<s.length();i++){
           if(s.charAt(i)>='a' && s.charAt(i)<='z') {
               set.add(s.charAt(i));
           }
       }
       System.out.println(set.size());
    }
}
