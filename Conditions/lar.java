package Conditions;

import java.util.Scanner;

public class lar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int p = sc.nextInt();
        int o = sc.nextInt();
        if(n>p){
            if(n>o){
                System.out.println("n is greatest");
            }else{
                System.out.println("O is greatest");
            }
        }else{
            System.out.println("P is greatest");
        }
        sc.close();
    }
}
