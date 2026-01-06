package Recursion;

public class r5 {
    public static void printSq(int i , int n, int x){
        
        if(i == n){
            x = x*(x-n);;
            System.out.print(x+" ");
            return;
        }
        x = x*(x-n);
        printSq(i+1, n, x);
    }
    public static void main(String[] args) {
        // int n = 4;
        printSq(1, 4, 3);
    }
}
