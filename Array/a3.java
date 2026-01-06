package Array;

import java.util.Scanner;

public class a3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int number[] = new int[size];

        
        // Loop for taking input array 
        for(int i = 0;i<size;i++){
            number[i] = sc.nextInt();
        }

        // loop for finding index of 'x' number
        int x = sc.nextInt();
        for(int i = 0; i<size;i++){
            if(number[i] == x){
            System.out.println("The index for the number is : "+i);
        }
    }
        sc.close();
    }
}
