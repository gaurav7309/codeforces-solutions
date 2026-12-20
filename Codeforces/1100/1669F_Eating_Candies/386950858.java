// Codeforces: https://codeforces.com/contest/1669/F
// Problem: Eating Candies
// Submission: https://codeforces.com/contest/1669/submission/386950858
// Language: Java 21
// Submitted: 2026-08-13T18:18:37.000Z
// Rating: 1100


import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int sum1 = 0;
            int sum2 = 0;
            int c = 0;
            int ans = 0;

            int left = 0;
            int right = n - 1;

            while (left <= right) {

                if (sum1 <= sum2) {
                    sum1 += arr[left];
                    left++;
                } else {
                    sum2 += arr[right];
                    right--;
                }

                if (sum1 == sum2) {
                    c = left + (n - 1 - right);
                    ans = Math.max(ans, c);
                }
            }

            System.out.println(ans);
        }
    }
}
