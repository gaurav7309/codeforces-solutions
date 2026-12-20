// Codeforces: https://codeforces.com/contest/2267/B
// Problem: Fashionable Array
// Submission: https://codeforces.com/contest/2267/submission/392056826
// Language: Java 21
// Submitted: 2026-09-25T16:11:04.000Z
// Rating: 800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();

            int[] freq = new int[101];

            for (int i = 0; i < n; i++) {
                int x = sc.nextInt();
                freq[x]++;
            }

            for (int count = 1; count <= n; count++) {
                for (int x = 100; x >= 1; x--) {
                    if (freq[x] >= count) {
                        System.out.print(x + " ");
                    }
                }
            }

            System.out.println();
        }
    }
}
