package Sorting_2;

public class s1 {
    public static void main(String[] args) {
        int arr[] = {1,0,2,3,4,5,6};
        // int idx = 0; 
        for(int i = 0;i<arr.length-1;i++){
            boolean isSorted = true;
            if(arr[i]>arr[i+1]){
                
                int temp = arr[i];
                arr[i] = arr[i+1];
                arr[i+1] = temp;
       
            }

        }
      
    }
}
