package practice_assignments;

import java.util.Scanner;

public class p1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int n = sc.nextInt();
        while(n > 0){
            int rem = n % 10;
            sum += rem;
            n /= 10;
        }
        System.out.println(sum);
        sc.close();
    }
}
