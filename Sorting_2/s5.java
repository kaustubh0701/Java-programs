package Sorting_2;

public class s5 {
    public static void PrintArr(int arr[]){
        for(int i = 0;i<arr.length-1;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {5,-2,6,7,2,0,7,2};
        int  n = arr.length;
        for(int i = 0;i<n-1;i++){
            int min = Integer.MAX_VALUE;
            int midx = -1;
            for(int j = i;j<n;j++){
                if(arr[j] < min){
                    min = arr[j];
                    midx = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[midx];
            arr[midx]=  temp;
        }
        PrintArr(arr);
    }
}
