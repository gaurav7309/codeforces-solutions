// Codeforces: https://codeforces.com/contest/339/B
// Problem: Xenia and Ringroad
// Submission: https://codeforces.com/contest/339/submission/402090678
// Language: Java 21
// Submitted: 2026-12-14T10:16:49.000Z
// Rating: 1000


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] a = new int[m];

        for (int i = 0; i < m; i++) {
            a[i] = sc.nextInt();
        }
        long ans =  0;
        ans+=a[0]-1;
        // then chack for the array if the ele are the grether or thr equal to the previois value then just subtrace with the previos and the current ele and if the ele are the smaller then this n-arr[i-1]+arr[i] use
        for(int i = 1;i<m;i++){
            if(a[i]>=a[i-1]){
                ans+=a[i]-a[i-1];

            }
            else{
                ans+=n-a[i-1]+a[i];
            }
        }
        System.out.println(ans);
    }
}
