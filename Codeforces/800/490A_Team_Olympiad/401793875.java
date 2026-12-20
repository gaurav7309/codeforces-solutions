// Codeforces: https://codeforces.com/contest/490/A
// Problem: Team Olympiad
// Submission: https://codeforces.com/contest/490/submission/401793875
// Language: Java 21
// Submitted: 2026-12-11T18:16:55.000Z
// Rating: 800

import java.util.HashMap;
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        int[] a = new int[t];

        for (int i = 0; i < t; i++) {
            a[i] = sc.nextInt();
        }
        var mpone = new HashMap<Integer,Integer>();
        var mptwo = new HashMap<Integer,Integer>();
        var mpthree = new HashMap<Integer,Integer>();
        for(int i = 0;i<t;i++){
           if(a[i]==1){
               mpone.put(i+1, mpone.getOrDefault(a[i],a[i]));

           }
           else if(a[i]==2){
               mptwo.put(i+1,mpone.getOrDefault(a[i],a[i]));
           }
           else{
               mpthree.put(i+1,mpone.getOrDefault(a[i],a[i]));
           }
        }
        // then fins out the length of the all the hasmpmap out of the which has the minimum length conderoe that as the vasis of the min length of the mao thake the loop of the min sice then make the team
        int min = Math.min(mpone.size(),Math.min(mpthree.size(),mptwo.size()));
        int reset = 0;
        boolean flag = true;
        for(int i = 0;i<min;i++){
            int first = 0;
            int second = 0;
            int third = 0;
            // for finding the first team member of the team

            for(int key : mpone.keySet()){
               first = key;
                mpone.remove(key);
               break;
            }
            // for finding the secone memeber of the team
            for(int key : mptwo.keySet()){
                mptwo.remove(key);
                second = key;

                break;
            }
            // for find ing the third memeber of the team

            for(int key : mpthree.keySet()){
                third = key;
                mpthree.remove(key);
                break;
            }
            if(flag) {
                System.out.println(min);
                flag = false;
            }
            System.out.println(first+" "+second+" "+third);


        }
        if(flag){
            System.out.println(min);
        }
    }
}
