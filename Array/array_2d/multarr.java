package Array.array_2d;

public class multarr {
    public static void main(String[] args) {
        int[] arr = {-1,2,4,6,3,5,7,9};
        int n = arr.length;
        for(int i = 0;i<n;i++){
            if(arr[i] % 2 == 0){
                arr[i] = arr[i] + 10;
                System.out.println("The number is even : "+arr[i]+" ");
            }
            else{
                arr[i] = 2 * arr[i];
                System.out.println("The number is odd : "+arr[i]+" ");
            }
        }
    }
}
