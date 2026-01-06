package Recursion_2;

public class r4 {
    public static int PrintN(int a, int b){
        if(b == 0){
            return 1;
        }
        int call = PrintN(a, b/2);
        if(b % 2 == 0){
            return call * call;
        }
        else{
            return a * call * call;
        }
    }
    public static void main(String[] args) {
        System.out.print(PrintN(3, 5)+" ");
    }
}
