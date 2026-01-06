package Methods.Assignment;

import java.util.Scanner;

public class even {
    public static int square(int n){
        return n*n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("The square of the number is: "+square(n));
        sc.close();
        
    }
}
