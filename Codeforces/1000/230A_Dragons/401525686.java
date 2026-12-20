// Codeforces: https://codeforces.com/contest/230/A
// Problem: Dragons
// Submission: https://codeforces.com/contest/230/submission/401525686
// Language: Java 21
// Submitted: 2026-12-10T06:14:38.000Z
// Rating: 1000
import  java .util.*;
public class Main {
    public  static  class pair{
        int power;
        int bonus;
        pair(int power, int bonus){
            this.power  = power;
            this.bonus = bonus;
        }
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s  =sc.nextInt();
        int n = sc.nextInt();
        var pq = new PriorityQueue<pair>((a,b) -> {
            if (a.power == b.power) {
                return Integer.compare(b.bonus, a.bonus);
            } else {
                return Integer.compare(a.power, b.power);
            }
        });
 
        while(n-->0){
            int xi = sc.nextInt();
            int yi = sc.nextInt();
            pq.add(new pair(xi,yi));
        }
        boolean flag = true;
        while(!pq.isEmpty()){
            pair use = pq.poll();
            if(use.power<s){
                s+=use.bonus;
            }
            else{
                System.out.println("NO");
                flag = false;
                break;
            }
        }
        if(flag){
            System.out.println("YES");
        }
 
    }
}
