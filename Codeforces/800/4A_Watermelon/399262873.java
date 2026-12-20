// Codeforces: https://codeforces.com/contest/4/A
// Problem: Watermelon
// Submission: https://codeforces.com/contest/4/submission/399262873
// Language: Java 21
// Submitted: 2026-11-20T17:32:45.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();

        if (w > 2 && w % 2 == 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
