package Recursion_2;

public class reverse {
    public static int Printrev(int num, int rev){
        if(num == 0){
            // System.out.print(rev+" ");
            return rev ;
        }
        return Printrev(num/10, rev*10+num%10);
    }
    public static void main(String[] args) {
        int n = 1234;
        System.out.print(Printrev(n, 0)+" ");
    }
}
