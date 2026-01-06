package String;

import java.util.Scanner;

public class s3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentecnce = sc.nextLine();
        String name = sentecnce.substring(11);
        System.out.println(name);
    }
}
