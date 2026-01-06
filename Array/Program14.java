package Array;

import java.util.Scanner;

public class Program14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int b = sc.nextInt();
        int area = l * b;
        int perimeter = 2 * (l+b);
        if(area > perimeter){
            System.out.print("The area is greater !");
        }else{
            System.out.println("Perimeter bada hai ji!");
        }
    }
}
