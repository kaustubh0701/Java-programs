package Array;

import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n % 2 == 0){
            System.out.print("It is a even number");
        }
        else{
            System.out.println("It is a odd number");
        }
        sc.close();
    }
}
