package Conditions;

import java.util.Scanner;

public class least {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int o = sc.nextInt();
        int p = sc.nextInt();
        if(n<o && n<p )
        {
            System.out.println("least number:"+n);
        }
        else if (o<n && o<p) {
            System.out.println("least num:"+o);
        }
        else
        {
            System.out.println("least num:"+p);
        }
        sc.close();
    }
}
