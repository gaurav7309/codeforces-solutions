// Codeforces: https://codeforces.com/contest/41/A
// Problem: Translation
// Submission: https://codeforces.com/contest/41/submission/400506255
// Language: Java 21
// Submitted: 2026-12-01T10:56:09.000Z
// Rating: 800
import java.util.Scanner;
 
public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
 
       String s = sc.next();
       String t = sc.next();
       boolean g = false;
       if(s.length()!= t.length()){
         System.out.println("NO");
          g =  true;
}
        if(!g){
       StringBuilder st = new StringBuilder(t);
       st.reverse();
           t = st.toString();
           boolean flag   =  false;
       for(int i = 0;i<t.length();i++){
           if(t.charAt(i)!=s.charAt(i)){
               System.out.println("NO");
               flag  = true;
               break;
           }
       }
       if(!flag) {
           System.out.println("YES");
       }
}
    }
}
