// Codeforces: https://codeforces.com/contest/1883/B
// Problem: Chemistry
// Submission: https://codeforces.com/contest/1883/submission/399777154
// Language: Java 21
// Submitted: 2026-11-25T08:29:22.000Z
// Rating: 900

import java.util.HashMap;
import java.util.Scanner;

public class Main{
   public  static void main(String[] args) {
       Scanner sc =  new Scanner(System.in);
       int t = sc.nextInt();
       while(t-->0){
           int n = sc.nextInt();
           int k = sc.nextInt();
           String s  = sc.next();
            var mp = new HashMap<Character, Integer>();
           for(int i = 0;i<n;i++){
               mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
           }
           // check fo rht the odd no of the lfreq are the woth the range of tghe k
           int check = 0;
           for(char key : mp.keySet()){
               if(mp.get(key)%2!=0){
                 check++;
               }
           }
           if(check-1<=k){
               System.out.println("Yes");
           }
           else{
               System.out.println("No");
           }
       }
  }// ttrraakkttoorr
}

