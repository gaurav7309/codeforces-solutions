// Codeforces: https://codeforces.com/contest/318/A
// Problem: Even Odds
// Submission: https://codeforces.com/contest/318/submission/401474903
// Language: Java 21
// Submitted: 2026-12-09T16:15:59.000Z
// Rating: 900

import java.util.*;
 
public class Main {
  public  static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      long n = sc.nextLong();
      long k = sc.nextLong();
      // find out the odd and the even no of the ele are the present in the reange 1 to n
      long even  = 0;
      long odd = 0;
       if(n%2==0){
           odd = n/2;
           even  = n/2;
       }
       else {
           odd = n/2+1;
           even  = n/2-1;
       }
       if(k<=odd){
           System.out.println(2*k-1);
       }
       else {
           long use = k-odd;
           System.out.println(2*use);
       }
 
    }
}
