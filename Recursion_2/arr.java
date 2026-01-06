package Recursion_2;

public class arr {
    public static void main(String[] args) {
        int arr[] = {7,8,9,34,76,21};
        // int n = arr.length -1;
        Printrec(arr, 0);
    }
    public static void Printrec(int arr[],int idx){
        if(idx == arr.length) return;
        Printrec(arr, idx+1);
     System.out.print(arr[idx]+" ");
    }
}
