package Recursion_2;

public class rev6 {
    public static void PrintFibo(int a, int b,int n){
        if(n == 0 ){
                return;
        }
        int c  = a+b;
        System.out.print(c+" ");
        PrintFibo(b, c, n-1);



        // int fibon = PrintFibo(, b);
    }
    public static void main(String[] args) {
        int a = 0;
        int b = 1;
        int n = 7;
        PrintFibo(a, b, n-2);

    }
}
