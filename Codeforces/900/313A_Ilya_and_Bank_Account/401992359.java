// Codeforces: https://codeforces.com/contest/313/A
// Problem: Ilya and Bank Account
// Submission: https://codeforces.com/contest/313/submission/401992359
// Language: Java 21
// Submitted: 2026-12-13T12:02:44.000Z
// Rating: 900

 
import java.util.Scanner;
 
public class Main {
 
 
    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
 
 
           int n = sc.nextInt();
//           boolean flag = true;
           if(n>0){
               System.out.println(n);
//               flag = false;
           }
           else{
               n = -n;
               String s1 = Integer.toString(n);
               StringBuilder s = new StringBuilder(s1);
               // then chack for the last ans the second last difit if any one chack which id the maximum out of the maximum delce that digit from the number which the he;p of the string builder
               int last  = s.charAt(s.length()-1)-'0';
               int secondlast = s.charAt(s.length()-2)-'0';
               if(last>=secondlast){
                   s.deleteCharAt(s.length()-1);
               }
               else{
                   s.deleteCharAt(s.length()-2);
               }
               // then delete the max ele from thesteingbuilder
 
                s1 = s.toString();
               int ans = Integer.parseInt(s1);
               System.out.println(-ans);
 
           }
          // again the string conver to the number
 
 
           sc.close();
       }
 
}
