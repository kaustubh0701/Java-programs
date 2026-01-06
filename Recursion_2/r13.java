package Recursion_2;

import java.util.Scanner;

public class r13 {
    public static int PrintFibo(int n){
        if(n == 0 || n == 1) return n;
        return PrintFibo(n-1)+PrintFibo(n-2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(PrintFibo(n));
    }
}
