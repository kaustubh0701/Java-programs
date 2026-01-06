package Recursion_2;

import java.util.Scanner;

public class rev11 {
    public static int Printrev(int num  , int r){
        // if()
        if(num == 0) return r;

        return Printrev(num/10, r*10+num%10);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(Printrev(num, 0)+" ");
    }
}
