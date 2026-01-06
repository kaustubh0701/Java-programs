import java.util.Scanner;

public class percent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int per = sc.nextInt();
        if(per >= 81 && per <=100){
            System.out.println("Grade : Very Good");
        }
        else if (per>=61 && per>=80) {
            System.out.println("Grade : Good");
        }
        else if (per >= 40 && per<= 60) {
            System.out.println("Grade : Average");
        }
        else
        {
            System.out.println("The student is failed");
        }
        sc.close();
    }
}
