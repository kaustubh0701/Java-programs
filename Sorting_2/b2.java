package Sorting_2;

public class b2 {
    public int search(int arr[], int target){
        int n = arr.length;
        int idx = -1;
        int l =0,h=n-1;
        while(l <= h){
            int mid = (l+h)/2;
            if(arr[mid]>target){
                h = mid - 1;
            }
            else if(arr[mid] < target){
                l = mid + 1;
            }
            else{
                idx = mid;
                h = mid -1;
            }
        }
        return  -1;

    }
    public static void main(String[] args) {
        int arr[] = {1,1,2,2,2,3,4,5,5,5,6,7,8,11};
        int ans  = search
    }
}
