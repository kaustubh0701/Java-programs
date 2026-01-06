package Conditions;

import java.util.Scanner;

public class profit {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    int sep = sc.nextInt();
    int cep = sc.nextInt();
    if (sep >= cep)
    {
        System.out.println("Profit");
    }else{
        System.out.println("Loss");
    }
    sc.close();
}
}
