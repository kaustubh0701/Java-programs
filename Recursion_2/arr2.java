package Recursion_2;

public class arr2 {
    public static void main(String[] args) {
        int arr[] = {5,4,7,12,76,34,5};
        int ele = 76;
        System.out.println(exits(arr, ele,0));
    }

    public static boolean exits(int[] arr, int ele, int idx) {
        if(idx == arr.length) return false;
        if(arr[idx] == ele) return true;

        return exits(arr, ele, idx+1);
        // throw new UnsupportedOperationException("Unimplemented method 'exits'");
    }
}
