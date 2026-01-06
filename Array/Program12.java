package Array;

import java.util.Scanner;

public class Program12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n>=1000 && n<10000){
            System.out.println("It is a four digit number");
        }else{
            System.out.println("Haula hai kya re!");
        }
    }
}
