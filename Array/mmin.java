package Array;

import java.util.Scanner;

public class mmin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int min = 0;
        int[] nums = {-1,2,4,-7,3,2,6};
        for(int i =0;i<nums.length;i++){
            if(nums[i]<min){
                min = nums[i];
            }
        }
        System.out.print(min+" ");
     }
}
