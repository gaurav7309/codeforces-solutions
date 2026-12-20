// Codeforces: https://codeforces.com/contest/1742/A
// Problem: Sum
// Submission: https://codeforces.com/contest/1742/submission/400829189
// Language: Java 21
// Submitted: 2026-12-04T12:05:03.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
  public  static void main(String[] args) {
      Scanner sc =new Scanner(System.in);
      int t = sc.nextInt();
      while (t-->0){
          int a = sc.nextInt();
          int b = sc.nextInt();
          int c = sc.nextInt();
          if(a+b==c || b+c==a|| c+a==b){
              System.out.println("YES");
          }
          else {
              System.out.println("NO");
          }
      }
    }
}
