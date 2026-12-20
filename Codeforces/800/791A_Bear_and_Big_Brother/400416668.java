// Codeforces: https://codeforces.com/contest/791/A
// Problem: Bear and Big Brother
// Submission: https://codeforces.com/contest/791/submission/400416668
// Language: Java 21
// Submitted: 2026-11-30T13:35:19.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a  = sc.nextInt();
        int b = sc.nextInt();
        int ans = 0;
        while(a<=b){
            ans++;
            a = a*3;
            b = b*2;

        }
        System.out.println(ans);
    }
}
