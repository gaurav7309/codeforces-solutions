// Codeforces: https://codeforces.com/contest/266/B
// Problem: Queue at the School
// Submission: https://codeforces.com/contest/266/submission/402654507
// Language: Java 21
// Submitted: 2026-12-18T05:28:26.000Z
// Rating: 800
 
import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int n = sc.nextInt();
        int t = sc.nextInt();
        String s = sc.next();
 
        StringBuilder st = new StringBuilder(s);
 
        for (int j = 0; j < t; j++) {
            for (int i = 0; i < n; i++) {
                int use = 0;
                int idx = i;
                boolean flag = true;
 
                if (st.charAt(i) == 'B') {
                    while (use != 1 && idx < n - 1) {
                        if (st.charAt(idx) == 'B') {
 
                            if (idx + 1 < n && st.charAt(idx + 1) == 'G') {
                                char use1 = st.charAt(idx);
 
                                st.setCharAt(idx, st.charAt(idx + 1));
                                st.setCharAt(idx + 1, use1);
 
                                flag = false;
                            }
                        }
 
                        idx++;
                        use++;
                    }
                }
 
                if (!flag) {
                    i = i + 1;
                }
            }
        }
 
        System.out.println(st.toString());
    }
}
