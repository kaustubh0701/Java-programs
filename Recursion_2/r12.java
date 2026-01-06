package Recursion_2;

public class r12 {
    public static void Gcd(int a, int b, int n){
        if(n == 0  ) return;
        int c = a+b;
         Gcd(b, c, n-1);
    }
    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        int n = 7;
        System.out.print(Gcd(a, b, n-2));

    }
}
