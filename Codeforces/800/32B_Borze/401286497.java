// Codeforces: https://codeforces.com/contest/32/B
// Problem: Borze
// Submission: https://codeforces.com/contest/32/submission/401286497
// Language: Java 21
// Submitted: 2026-12-08T09:39:11.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
         Scanner sc  = new Scanner(System.in);
         String s = sc.next();
          char []  a = s.toCharArray();
          String ans = "";
          for(int i = 0;i<a.length;i++){
             if(a[i]=='.'){
                ans+='0';
             }
              else if(i+1<a.length && a[i]=='-' && a[i+1]=='.'){
                  ans+='1';
                  i++;
             }
              else if(i+1<a.length && a[i]=='-' && a[i+1]=='-'){
                  ans+='2';
                  i+=1;
             }
          }
       System.out.println(ans);
    }

}
