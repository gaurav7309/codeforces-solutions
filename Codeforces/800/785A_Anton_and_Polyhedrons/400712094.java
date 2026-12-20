// Codeforces: https://codeforces.com/contest/785/A
// Problem: Anton and Polyhedrons
// Submission: https://codeforces.com/contest/785/submission/400712094
// Language: Java 21
// Submitted: 2026-12-03T10:14:23.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = 0;
        while(n-->0){
            String s = sc.next();
            if(s.equals("Tetrahedron")){
                ans+=4;
            }
            else if(s.equals("Cube")){
                ans+=6;
            }
            else if(s.equals("Octahedron")){
                ans+=8;
            }
            else if(s.equals("Dodecahedron")){
                ans+=12;
            }
            else{
                ans+=20;
            }
        }
        System.out.println(ans);
    }
}
