// Codeforces: https://codeforces.com/contest/160/A
// Problem: Twins
// Submission: https://codeforces.com/contest/160/submission/401771435
// Language: Java 21
// Submitted: 2026-12-11T16:25:24.000Z
// Rating: 900


import java.util.*;

public class Main {
  public   static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
      int [] a = new int[n];
      for(int i = 0;i<n;i++){
          a[i] = sc.nextInt();

      }
      Arrays.sort(a);
      int [] prefix_sum = new int[n];
      prefix_sum[0] = a[0];
      // then find otu the prefixsum of the array
      for(int i = 1;i<n;i++){
          prefix_sum[i] = prefix_sum[i-1]+a[i];

      }
      boolean flag = true;
      // then find  keepong the main logic the logic is the we have to keep that the minimnum valur of the him so that the monkey have to him the grather int he minum no of the step for h this we tatke the loop feom the n-1 and to tilll i= 0 and the each of the time i have tot check for the int use =  prefixsum[i]-prefixsum[i-1] and each of the time chack for the use is the greather than the prefi\x[i-1] if this is the correct then we hvae to return the n-1-i;
      for(int i = n-1;i>=0;i--){
          int use = prefix_sum[n-1]-prefix_sum[i];
          if( use>prefix_sum[i]){
              System.out.println(n-i-1);
              flag = false;
              break;
          }
      }
      if(flag){
          System.out.println(n);
      }
    }
}
