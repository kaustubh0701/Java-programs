package Array;

import java.util.Scanner;

public class max {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = {-1,2,0,9,90,87,29,-9};
        int n = arr.length;
        int min = arr[0];

        for(int i = 0;i<n;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.print(min+" ");
    }
}
