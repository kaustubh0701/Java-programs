package Conditions;

import java.util.Scanner;

public class mod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        if(x < 0)
        {
            System.out.println(-x);
        }
        else{
            System.out.println(x);
        }
        sc.close();
        
    }
}
