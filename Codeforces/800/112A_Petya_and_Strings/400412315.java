// Codeforces: https://codeforces.com/contest/112/A
// Problem: Petya and Strings
// Submission: https://codeforces.com/contest/112/submission/400412315
// Language: Java 21
// Submitted: 2026-11-30T12:50:50.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();
        String use1 = s1.toLowerCase();
        String use2 = s2.toLowerCase();
        if(use2.equals(use1)){
            System.out.println(0);
        }
        else if(use2.compareTo(use1)>0){
            System.out.println(-1);
        }
        else{
            System.out.println(1);
        }
    }
}
