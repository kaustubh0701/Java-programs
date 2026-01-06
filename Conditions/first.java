package Conditions;

import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int  x = sc.nextInt();
        if ( x % 2 == 0)
        {
            System.out.println("The number is even ");
        }
        else{
            System.out.println("the number is odd");
        }
        sc.close();
    }
}
