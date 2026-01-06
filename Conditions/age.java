package Conditions;

import java.util.Scanner;

public class age {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ram = sc.nextInt();
        int shyam = sc.nextInt();
        int Ajay = sc.nextInt();
        if(ram < shyam){
            if(ram < Ajay){
                System.out.println("Ram is youngest");
            }else{
                System.out.println("Ajay is youngest");
            }
        }
        else if (shyam < Ajay){
            System.out.println("Shyam is youngest");
        }
        else{
            System.out.println("Ajay is young");
        }
        sc.close();

    }
}
