package Array;

public class wave {
    public static void main(String[] args) {
        
    
    int arr[] = {1,2,3,4,5};
    int n = arr.length;
    // int i = 0;
    for(int i = 0 ;i<n;i=i+2){
        if(i == n-1) break;
        int temp = arr[i];
        arr[i] = arr[i+1];
        arr[i+1] = temp;
    }
        for(int ele : arr){
            System.out.print(ele+" ");
            // break;
        }
    }
}

