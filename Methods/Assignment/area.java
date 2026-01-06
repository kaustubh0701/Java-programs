package Methods.Assignment;

import java.util.Scanner;

public class area {
    public static void odd(){
        int a,b;
        for(int i = a;i<=b;i++){
            if(i%2 != 0  ){
                System.out.println(i);
            }else{
                System.out.println("Provide valid numbers.");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("the odd numbers are :"+ odd(a, b));
        sc.close();
    }
}
