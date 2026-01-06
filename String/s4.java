package String;

import java.util.Scanner;

public class s4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sen = "tonystark";
        String name = sen.substring(0, sen.length()-5);
        System.out.println(name);
    }
}
