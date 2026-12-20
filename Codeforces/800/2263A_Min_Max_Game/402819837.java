// Codeforces: https://codeforces.com/contest/2263/A
// Problem: Min Max Game
// Submission: https://codeforces.com/contest/2263/submission/402819837
// Language: Java 21
// Submitted: 2026-12-19T13:31:39.000Z
// Rating: 800


import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            // we have to start the  valur from the  when thr ele are the nest are the zero other wise skip all teh ele
            // convert the ele in the arraylist so thay the operation of the may become the correct
            var list = new ArrayList<Integer>();

            for( int i = 0;i<n;i++){
                list.add(a[i]);
            }
            int  check = 0;
            // then identify the where is start the  value is the 1 then o this the state where we have to start the operation which is the mention in the queston
            for(int i = 0;i<list.size();){
                if(list.size()==1){
                    break;
                }
                // Bessie should not merge 1,1 (it would delete a 1)
                else if(check%2==0 && i+1<list.size() && list.get(i)==1 && list.get(i+1)==1){
                    i++;
                    continue;
                }
// Elsie should not merge 0,0 (it would delete a 0)
                else if(check%2==1 && i+1<list.size() && list.get(i)==0 && list.get(i+1)==0){
                    i++;
                    continue;
                }
                else if(check%2==0 && i+1<list.size()){
                    int max = Math.max(list.get(i),list.get(i+1));
                    list.set(i,max); list.set(i+1,max);
                    list.remove(i);
                    check++;
                    i = 0;
                }
                else if(check%2==1 && i+1<list.size()){
                    int min = Math.min(list.get(i),list.get(i+1));
                    list.set(i,min); list.set(i+1,min);
                    list.remove(i);
                    check++;
                    i = 0;
                }
                else {
                    break;
                }

            }
            if(list.get(0)==1){
                System.out.println("Bessie");
            }
            else{
                System.out.println("Elsie");
            }
        }

    }
}
