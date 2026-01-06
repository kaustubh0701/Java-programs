package Recursion_2;

public class r3 {
    public static int PrintA(int a,int b){
        if(b == 0){
            return 1;
        }
        
        return a * PrintA(a, b-1);
        
    }
    public static void main(String[] args) {
    //   PrintA(2, 3);
      System.out.println(PrintA(2, 3));
    }
}
