package Loop;

import java.util.Scanner;

public class k1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int a = 4;
        for(int i = 1;i<=x;i++){
            System.out.println(a);
            a += 3;
        }
        sc.close();
    }
}
