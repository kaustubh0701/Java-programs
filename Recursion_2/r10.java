package Recursion_2;

import java.util.Scanner;

public class r10 {
    public static int PrintPow(int a, int b){
        if(b == 0 ) return 1;
        if(b % 2 == 0){
            int ans = PrintPow(a, b/2);
            return ans*ans;
        }else{
            int ans = PrintPow(a, b/2);
            return ans*ans*a;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b = sc.nextInt();
        System.out.println(PrintPow(2, b));
    }
}
