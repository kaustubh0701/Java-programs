package Recursion;

// import java.util.Scanner;

public class r2 {
    public static void PrintSum(int i , int n , int sum){
        if(i == n ){
            sum = sum+i;
            System.out.print(sum+" ");
            return;
        }
        sum = sum + i;
        PrintSum(i+1, n, sum);
    }
    public static void main(String[] args) {
        PrintSum(1, 4, 0);
    }
}
