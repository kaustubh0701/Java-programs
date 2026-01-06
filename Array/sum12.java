package Array;

import java.util.Scanner;

public class sum12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int target = sc.nextInt();
        int nums[] = {1,2,4,5,3};
        for(int i = 0 ;i<nums.length;i++){
            for(int j = 1;j<nums.length;j++){
                if(nums[i]+nums[j] == target){
                    System.out.print("target found in the array ! : "+nums[i]+","+nums[j]);
                    break;
                }
                else{
                    // System.out.print("YEh kya baak rahe hoo");
                    break;
                }
            }
        }
    }
}
