package Recursion_2;

import java.util.Scanner;

public class rev8 {
    public static void PrintDecre_Incre(int n){
        if(n == 0){
            return;
        }
        System.out.print(n+" ");
        PrintDecre_Incre(n-1);
        System.out.print(n+" ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PrintDecre_Incre(n);
        sc.nextInt();
        sc.close();
    }
}
