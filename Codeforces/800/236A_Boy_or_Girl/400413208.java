// Codeforces: https://codeforces.com/contest/236/A
// Problem: Boy or Girl
// Submission: https://codeforces.com/contest/236/submission/400413208
// Language: Java 21
// Submitted: 2026-11-30T13:00:15.000Z
// Rating: 800


import java.util.*;

public class Main {
     public  static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        String s = sc.next();
        var st = new HashSet<
                Character>();
        int n = s.length();

        for(int i = 0;i<n;i++){
            st.add(s.charAt(i));

        }
        if(st.size()%2==0){
            System.out.println("CHAT WITH HER!");
        }
        else{
            System.out.println("IGNORE HIM!");
        }
    }
}
