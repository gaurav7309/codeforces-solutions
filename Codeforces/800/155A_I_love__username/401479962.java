// Codeforces: https://codeforces.com/contest/155/A
// Problem: I_love_\%username\%
// Submission: https://codeforces.com/contest/155/submission/401479962
// Language: Java 21
// Submitted: 2026-12-09T17:01:28.000Z
// Rating: 800

import java.util.*;
public class Main {
  public  static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] a  = new int[n];
        for(int i = 0;i<n;i++){
            a[i] = sc.nextInt();
        }
        int ans = 0;
        for(int i = 1;i<n;i++){
            // for the find  the strictly gretter thatn the ele of the all previous
            boolean flag1 = true;
            boolean flag2 = true;
            for(int j = 0;j<i;j++){
                if(a[i]>a[j]){
                   continue;
                }
                else{
                    flag1 = false;
                    break;
                }
            }
            if(flag1){
                ans+=1;
            }
            // for the checking  the ele inthe previos smallest ele are alll the ele are the small ir the samll then we have to ans ++ other nothing to tso
            for(int j = 0;j<i;j++){
                if(a[i]<a[j]){
                    continue;
                }
                else{
                    flag2 = false;
                    break;
                }
            }
            if(flag2){
                ans+=1;
            }
        }
      System.out.println(ans);
    }
}
