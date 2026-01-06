package Recursion_2;

// import java.util.Scanner;

public class rev9 {
    public static int Fact(int n){
        if(n == 0  ||    n == 1) return 1;
        // int xpown = Fact(n-1);
        int ans = n * Fact(n-1);
        // System.out.print(xpow+" ");
        // return xpow;
        return ans;
    }
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        System.out.print(Fact(4));
        // sc.close();
       
    }
}
