package Array.array_2d;

import java.util.Scanner;

public class search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int[] arr= {1,2,3,4,5,32,6};
        for(int i =0;i<arr.length;i++){
            if(arr[i] == x){
                System.out.println("The number is found : "+arr[i]);
            }else{
                System.out.print("Bakchodi mt kr!");
                return;
            }
        }
    }
}
