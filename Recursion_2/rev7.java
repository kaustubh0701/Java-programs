package Recursion_2;

import java.util.Scanner;

public class rev7 {
    public static void PrintN(int x, int n){
        if(x>n) return;
        System.out.print(x+" ");
        PrintN(x+1, n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PrintN(1,n);
    }
}
