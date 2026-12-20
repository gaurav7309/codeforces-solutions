// Codeforces: https://codeforces.com/contest/2264/A
// Problem: Rumb Needs a Hand
// Submission: https://codeforces.com/contest/2264/submission/402806854
// Language: Java 21
// Submitted: 2026-12-19T11:33:29.000Z
// Rating: 800

import java.util.ArrayList;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while(t-->0) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            ArrayList<Integer>  list =  new ArrayList<>();

            for(int i = 0;i<n;i++){
                if(a[i]!=i+1){
                    list.add(a[i]);
                }
            }
//            Collections.sort(list,Collections.reverseOrder());
            int p = 0; int q = list.size()-1;
            while(p<q){
                int temp = list.get(p);
                list.set(p,list.get(q));
                list.set(q,temp);
                p++;
                q--;
            }
            int use = 0;
            boolean flag = true;
            // then reversre the list then check now the corrext poistion  is the correct value or the keeping or not thisis the main phenomina of the qestion
            for(int i = 0;i<n;i++){
               if(a[i]!=i+1){
                   if(list.get(use)==i+1){
                       a[i] = list.get(use++);
                   }
                   else{

                       System.out.println("NO");
                       flag  = false;
                       break;
                   }
               }
            }
            if(flag){
                System.out.println("YES");
            }
        }

    }
}
