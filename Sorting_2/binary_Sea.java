package Sorting_2;

public class binary_Sea {
    public static int search(int arr[], int target){
        int n = arr.length;
        int l = 0, h = n-1;
        int mid  = l + h / 2;
        while(l<=h){
            if(arr[mid] > target){
                h = mid - 1;
            }else if(arr[mid] < target){
                l = mid + 1;
            }else{
                return mid; 
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int arr[] = {-1,0,3,5,9,12};
        System.out.println(search(arr, 9));
    }
}
