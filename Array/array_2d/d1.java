package Array.array_2d;

import java.util.Scanner;



public class d1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        int[][] number = new int[rows][cols];
        // rows
        for(int i = 0; i<rows;i++){
            for(int j = 0;j<cols;j++){
                number[i][j] = sc.nextInt();
            }
        }

        // for output and printing 'x'
        int x  = sc.nextInt();
        for(int i = 0 ;i<rows;i++){
            for(int j =0 ;j<cols;j++){
                if(number[i][j] == x){
                System.out.println("The indexing value for x is : "+i+","+j);
                }
            }
            System.out.println();
        }
    }
}
