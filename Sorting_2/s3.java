package Sorting_2;

public class s3 {
    public static void PrintArr(int arr[]){
        for(int i = 0;i<arr.length-1;i++){
            System.out.print(arr[i]+" ");   
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,4,3,5};
        int n = arr.length-1;
        for(int i =0 ;i<n-1;i++){
            for(int j = 0;j<n-1-i;j++){
                if(arr[j]<arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        PrintArr(arr);
    }
}
