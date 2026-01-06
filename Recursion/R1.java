package Recursion;

public class R1 {
    public static void PrintNum(int n ){
    if(n == 6){
        return;
    }
    System.out.print(n+" ");
    PrintNum(n+1);
}
    public static void main(String[] args) {
        int n = 1;
        PrintNum(n);
    }
}
