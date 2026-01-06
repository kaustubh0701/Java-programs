package String;

import java.util.Scanner;

public class s5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("Tony");
        System.out.println(sb);
        System.out.println(sb.charAt(0));
        sb.setCharAt(0, 'p');
        System.out.println(sb);
        sb.insert(0, 'S');
        System.out.println(sb);
        sb.delete(1, 2);
        System.out.println(sb);
    }
}
