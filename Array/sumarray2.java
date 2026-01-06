package Array;

public class sumarray2 {
    public static void main(String[] args) {
        int arr[] = {1,2,4,5,6};
        int n = arr.length+1;
        int sum = n*(n+1)/2;
        int arraySum = 0;
        for(int ele : arr) {arraySum = arraySum + ele;
        }
        System.out.println("The missing element is : ");
        System.out.print(sum - arraySum+" ");
    }
}
