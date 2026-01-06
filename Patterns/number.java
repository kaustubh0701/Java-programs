package Patterns;

import java.util.Scanner;

public class number {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int m = sc.nextInt();
        char n = sc.next().charAt(0);
        for(int i = 1;i<=n;i++){
            for(int j = 1;j<=n;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
