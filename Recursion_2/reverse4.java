package Recursion_2;

public class reverse4 {
    static int hcf = 1;
    public static int PrintHcf(int i ,int a , int b){
        if(a % i != 0 && b % i != 0){
            return 0;
        }
        System.out.print(hcf = i);
        return PrintHcf(i, a, b);
    }
    public static void main(String[] args) {
        PrintHcf(1, hcf, hcf)
    }
}
