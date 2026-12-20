// Codeforces: https://codeforces.com/contest/271/A
// Problem: Beautiful Year
// Submission: https://codeforces.com/contest/271/submission/400508925
// Language: Java 21
// Submitted: 2026-12-01T11:23:19.000Z
// Rating: 800


import java.util.*;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        var st = new HashSet<Integer>();
        boolean flag = true;

        while(flag){
            int temp = n+1;
            String check = Integer.toString(temp);
            while(temp!=0){
                st.add(temp%10);
                temp/=10;

            }
            if(st.size()==check.length()){
                System.out.println(Integer.parseInt(check));
                flag = false;
            }
            st.clear();
            n = Integer.parseInt(check);
        }


    }
}
