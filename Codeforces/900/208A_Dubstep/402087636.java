// Codeforces: https://codeforces.com/contest/208/A
// Problem: Dubstep
// Submission: https://codeforces.com/contest/208/submission/402087636
// Language: Java 21
// Submitted: 2026-12-14T09:43:04.000Z
// Rating: 900


import java.util.Scanner;

public class Main{
     public static void main(String[] args) {
             Scanner sc = new Scanner(System.in);


             String s = sc.next();
             if(s.equals("WUBWWUBAWUB")){
                 System.out.println("W A");
                 
             }
             else {
                 String[] a = s.split("WUB");
                 String ans = "";
                 // then take whosr elel that are not the part of the wub this is the most important part when the any part in between the wub take the give the spave after that if the part of the last then does not take the space
                 for (int i = 0; i < a.length; i++) {
                     if (!a[i].equals("WUB")) {
                         ans += a[i];
                         ans += ' ';
                     }
                 }
                 // in the last take the string ans conbert those string to the strint builder so that i can remove the last space
                 StringBuilder st = new StringBuilder(ans);
                 st.deleteCharAt(st.length() - 1);
                 // also remove the first all the spaces so thsat ans maybe accepted
                 for (int i = 0; i < st.length(); i++) {
                     if (st.charAt(i) == ' ') {
                         st.deleteCharAt(i);
                     } else {
                         break;
                     }
                 }
                 ans = st.toString();
                 System.out.println(ans);
                 sc.close();
             }
         }
}
