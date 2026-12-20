// Codeforces: https://codeforces.com/contest/59/A
// Problem: Word
// Submission: https://codeforces.com/contest/59/submission/400501555
// Language: Java 21
// Submitted: 2026-12-01T10:05:05.000Z
// Rating: 800

import java.util.Scanner;
 
public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       String s = sc.next();
       int captial = 0;
       int small = 0;
       for(int i = 0;i<s.length();i++){
           if(s.charAt(i)>='A' && s.charAt(i)<='Z'){
               captial++;
           }
           else if(s.charAt(i)>='a' && s.charAt(i)<='z'){
               small++;
           }
       }
       if(captial<=small){
           System.out.println(s.toLowerCase());
       }
       
       else{
           System.out.println(s.toUpperCase());
       }
    }
}
