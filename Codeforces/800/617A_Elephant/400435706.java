// Codeforces: https://codeforces.com/contest/617/A
// Problem: Elephant
// Submission: https://codeforces.com/contest/617/submission/400435706
// Language: Java 21
// Submitted: 2026-11-30T16:46:38.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
  public  static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int ans =  n/5;
      if(n%5!= 0){
          ans+= 1;
      }
      System.out.println(ans);



    }
}
