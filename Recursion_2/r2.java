package Recursion_2;

public class r2 {
    public static void printN(int i , int n ){
        if(i == n){
            System.out.print(i+" ");
            return;
        }
        System.out.print(i+" ");
        printN(i+1, n );

    }
    public static void main(String[] args) {
        printN(1, 5 ); 
    }
}
