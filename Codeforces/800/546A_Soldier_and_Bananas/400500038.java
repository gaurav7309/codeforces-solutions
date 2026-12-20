// Codeforces: https://codeforces.com/contest/546/A
// Problem: Soldier and Bananas
// Submission: https://codeforces.com/contest/546/submission/400500038
// Language: Java 21
// Submitted: 2026-12-01T09:47:57.000Z
// Rating: 800

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int k  = sc.nextInt();
       int n = sc.nextInt();
       int w = sc.nextInt();
       int ans = 0;
       for(int i = 0;i<w;i++){
           ans+= k*(i+1);
       }
       if(ans<=n){
           System.out.println(0);
       }
       else{
       System.out.println(ans-n);
}
    }
}
