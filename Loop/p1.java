package Loop;

import java.util.Scanner;

public class p1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int n = 0;
        for(int i = 2;i<=a-1;i++){
            if(a % i == 0){
            System.out.println("compsite number");
            n = 1;
            break;
            }
        }
        if(n == 0) System.out.println("prime number");
        sc.close();
    }
}
