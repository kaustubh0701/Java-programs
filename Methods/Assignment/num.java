package Methods.Assignment;

import java.util.Scanner;

public class num {
    public static void PrintNumDig(int n){
        int count = 0;
        while(n!=0){
            count++;
            n = n/10;
        }
        System.out.println(count);
        System.out.println(count*count);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PrintNumDig(n);
        sc.close();
    }
}
