package Conditions;

import java.util.Scanner;

public class sc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if (x % 5 == 0){
            System.out.println("The number is divisible");
        }
        else{
            System.out.println("No Bro");
        }
        sc.close();
    }
}
