package Methods.Assignment;

import java.util.Scanner;

public class odd {
    public static void PrintOddNum(int a,int b){
        
        for(int i =a;i<=b;i++){
            if(i%2 != 0){
              System.out.println("The odd numbers are :"+i);
            }

        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        PrintOddNum(a, b);
        sc.close();
    }
}
