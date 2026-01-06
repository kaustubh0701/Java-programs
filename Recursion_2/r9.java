package Recursion_2;

import java.util.Scanner;

public class r9 {
    public static int PrintPowe(int a, int b){
        if(b == 0) return 1; 

        int ans  = a * PrintPowe(a, b-1);
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.println(PrintPowe(a, 3));
    }
}
