package Sorting_2;

public class bubble {
    public static void PrintArr(int arr[]){
        for(int i = 0;i<arr.length-1;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
    int arr[] = {2,1,4,5,7,6};
    int n = arr.length;
    for(int i = 0;i<n-1;i++){
        int swap = 0;
        for(int j = 0;j<n-1-i;j++){
            if(arr[j]>arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;
                swap++;
            }
        }
        if(swap == 0) break;
    }
    PrintArr(arr);
}
}
