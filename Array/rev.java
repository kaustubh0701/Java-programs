package Array;

public class rev {
    public static void main(String[] args) {
        int arr[] = {-1,2,3,5,7,9,10};
        int n = arr.length;
        int i = 0, j = n-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(int ele : arr){
            System.out.print(ele+" ");
        }
    }
}
