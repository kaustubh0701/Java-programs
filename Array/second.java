package Array;

import java.util.Scanner;

public class second {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int max = 0;
        int smax = Integer.MIN_VALUE;
        // int m = 0;
        int arr[] = {1,2,3,4,5,7,10,199};
        // finding the largest element in the array
        for(int i = 0;i<arr.length;i++){
            if(arr[i]>max){
                max =arr[i];
            }
        }
        // System.out.println(max+" ");
        for(int i = 0;i<arr.length;i++){
            if(arr[i] > smax && arr[i]!= max){
                smax = arr[i];
            }
        }
         System.out.println(smax);

    }
}
