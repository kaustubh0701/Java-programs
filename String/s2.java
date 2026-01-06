package String;

import java.util.Scanner;

public class s2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name1 = "Kaustubh";
        String name2 = "Kaustubh";
        if(name1.compareTo(name2) == 0){
            System.out.println("The strings are equal");
        }else{
            System.out.println("Strings are not equal");
        }
    }
}
