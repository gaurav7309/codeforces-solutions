// Codeforces: https://codeforces.com/contest/50/A
// Problem: Domino piling
// Submission: https://codeforces.com/contest/50/submission/400297163
// Language: Java 21
// Submitted: 2026-11-29T09:19:40.000Z
// Rating: 800


import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int M = sc.nextInt();
        int N = sc.nextInt();
        int board_size  = M*N;
        int domino_size = 2;
        System.out.println(board_size/domino_size);
    }
}
