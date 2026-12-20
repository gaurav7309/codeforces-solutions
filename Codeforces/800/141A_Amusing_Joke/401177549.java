// Codeforces: https://codeforces.com/contest/141/A
// Problem: Amusing Joke
// Submission: https://codeforces.com/contest/141/submission/401177549
// Language: Java 21
// Submitted: 2026-12-07T09:32:31.000Z
// Rating: 800

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       String s =  sc.next();
       String t = sc.next();
       String u = sc.next();
       var mp = new HashMap<Character, Integer>();
        var mp_check = new HashMap<Character, Integer>();
       for(int i = 0;i<s.length();i++){
           mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);
       }
       for(int i = 0;i<t.length();i++){
           mp.put(t.charAt(i),mp.getOrDefault(t.charAt(i),0)+1);
       }
       for(int i = 0;i<u.length();i++){
           mp_check.put(u.charAt(i),mp_check.getOrDefault(u.charAt(i),0)+1);
       }
       boolean flag = true;
       if(mp.size()!=mp_check.size()){
           System.out.println("NO");
           flag = false;
       }
       if(flag){
       for(char key: mp_check.keySet()) {
           if (!mp.containsKey(key) || mp.get(key) != mp_check.get(key)) {
               System.out.println("NO");
               flag = false;
               break;
           }
       }
       }
       if(flag){
           System.out.println("YES");
       }



    }
}
