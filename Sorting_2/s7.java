package Sorting_2;

public class s7 {
    public static void PrintArr(int arr[]){
        for(int i = 0;i<arr.length-1;i++){
            System.out.println(arr[i]+" ");
        }

    }
    public static void main(String[] args) {
        int arr[] = {7,4,3,8,10,2};
        int target = 9;
        int n = arr.length ;
        for(int i = 0;i<n-1;i++){
            for(int j = n-1;j>i;j--){
                if(arr[i]+arr[j] == target){
                    System.out.print("Target pair found! : "+arr[i]+","+arr[j]);
                }
            }
        }
        PrintArr(arr);
    }
}
