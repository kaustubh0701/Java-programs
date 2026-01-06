package Conditions;

import java.util.Scanner;

public class check {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n > 9999 && n<1000000){
            System.out.println("IT is a three digit number");
        }else{
            System.out.println("it is not a three digit number");
        }
        sc.close();
    }
}
