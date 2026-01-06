package Conditions;

import java.util.Scanner;

// import javax.swing.plaf.synth.SynthSplitPaneUI;

public class rect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int b = sc.nextInt();
        int a = l*b;
        int peri = 2*(l+b);
        if ( a > peri)
        {
            System.out.println("The area is greater than perimeter");
        }else{
            System.out.println("The perimeter is greater");
        }
        sc.close();
    }
}
