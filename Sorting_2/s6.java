package Sorting_2;

// import java.lang.classfile.constantpool.IntegerEntry;

public class s6 {
    public static void PrintArr(int arr[]){
        for(int i = 0; i<arr.length-1;i++){
        System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[]  = {8,4,1,9,-3,6,5};
        int n = arr.length;
        for (int i = 0; i<n-1;i++){
            int max = Integer.MIN_VALUE;
            int midx = -1;
            for(int j= i;j<n;j++){
                if(arr[j] > max){
                    max = arr[j];
                    midx = j;
                }
            }
            // swap
            int temp = arr[i];
            arr[i] = arr[midx];
            arr[midx] = temp;
        }
        PrintArr(arr);
    }
}
