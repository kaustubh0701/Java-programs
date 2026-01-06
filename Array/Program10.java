package Array;

import java.util.Scanner;

public class Program10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cost_price  = sc.nextInt();
        int sell_price = sc.nextInt();
        int result = cost_price - sell_price;
        if(cost_price>sell_price){
            System.out.println("It is a loss incurred : "+result);
        }else{
            System.out.println("It is a profit");
        }
    }
}
