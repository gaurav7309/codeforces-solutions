// Codeforces: https://codeforces.com/contest/467/A
// Problem: George and Accommodation
// Submission: https://codeforces.com/contest/467/submission/401591363
// Language: Java 21
// Submitted: 2026-12-10T16:11:31.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
  public   static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int ans = 0;
      int n  = sc.nextInt();
      while(n-->0){
          int pi = sc.nextInt();
          int qi = sc.nextInt();
          if(pi<qi && qi-pi>=2){
              ans++;
          }
      }
      System.out.println(ans);
    }
}
