// Codeforces: https://codeforces.com/contest/118/A
// Problem: String Task
// Submission: https://codeforces.com/contest/118/submission/401778563
// Language: Java 21
// Submitted: 2026-12-11T16:43:06.000Z
// Rating: 1000
import java.util.Scanner;
 
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        s = s.toLowerCase();
        StringBuilder st =new StringBuilder();
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)=='a' ||s.charAt(i)=='e' ||s.charAt(i)=='i' ||s.charAt(i)=='o' ||s.charAt(i)=='u'||s.charAt(i)=='y'){
                continue;
            }
            else{
                st = st.append('.');
                st = st.append(s.charAt(i));
            }
        }
        String ans = st.toString();
        System.out.println(ans);
    }
}
