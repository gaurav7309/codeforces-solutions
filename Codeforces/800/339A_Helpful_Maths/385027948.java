// Codeforces: https://codeforces.com/contest/339/A
// Problem: Helpful Maths
// Submission: https://codeforces.com/contest/339/submission/385027948
// Language: Java 21
// Submitted: 2026-07-31T19:44:12.000Z
// Rating: 800
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != '+') {
                arr.add(s.charAt(i) - '0');
            }
        }

        Collections.sort(arr);

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < arr.size(); i++) {
            sb.append(arr.get(i));
            if (i != arr.size() - 1) {
                sb.append('+');
            }
        }

        System.out.println(sb.toString());
    }
}
