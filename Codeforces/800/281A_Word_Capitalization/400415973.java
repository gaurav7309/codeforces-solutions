// Codeforces: https://codeforces.com/contest/281/A
// Problem: Word Capitalization
// Submission: https://codeforces.com/contest/281/submission/400415973
// Language: Java 21
// Submitted: 2026-11-30T13:28:27.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
   public  static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       String s = sc.next();
       char ans =  s.charAt(0);
       char upper = Character.toUpperCase(ans);
       String result = "";
       result+=upper;
       for(int i = 1;i<s.length();i++){
           result+=s.charAt(i);

       }
       System.out.println(result);
    }
}
