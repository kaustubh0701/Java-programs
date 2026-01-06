package Sorting_2;

public class s4 {
    public static void PrintArr(int arr[]){
        for(int i = 0;i<arr.length-1;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {-1,0,2,3,4,0,8,0,10,12};
        int n = arr.length-1;
        for(int i = 0;i<n-1;i++){
            for(int j = 0;j<n-1-i;j++){
                if(arr[j] == 0){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        PrintArr(arr);
    }
}
