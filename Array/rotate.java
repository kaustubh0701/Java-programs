package Array;

import java.util.Scanner;

public class rotate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {2,4,6,8,10,12,14,16,18,20};
        int d = sc.nextInt();
        int n = arr.length;
        int i = 0, j = d-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        int k = d, m  = n-1;
        while(k<m){
            int temp = arr[k];
            arr[k] = arr[m];
            arr[m] = temp;
            k++;
            m--;
        }
        int s = 0 , c = n-1;
        while(s<c){
            int temp = arr[s];
            arr[s] = arr[c];
            arr[c] = temp;
            s++;
            c--;
        }
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
