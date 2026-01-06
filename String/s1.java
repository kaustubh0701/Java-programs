package String;

import java.util.Scanner;

public class s1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String lastname = sc.nextLine();
        System.out.println(name+" "+lastname);
        sc.close();
    }
}
