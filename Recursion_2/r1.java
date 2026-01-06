package Recursion_2;

public class r1 {
    public static void ajay(int n ){
        if(n == 5) return;
        System.out.println("Priya");
        ajay(n+1);
    }
    public static void main(String[] args) {
        ajay(1);
    }
}
