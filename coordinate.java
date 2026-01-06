import java.util.Scanner;

public class coordinate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        if(x>0 && y >0){
            System.out.println("They lie in the first quadrant");
        }
        else if (x<0 && y > 0) {
            System.out.println("They lie in 2nd quadrant");
        }
        else if(x<0 && y<0 ){
            System.out.println("They lie in 3rd Quarand"
            );
        }
        else{
            System.out.println("They lie in 4th quadrand");
        }
        sc.close();

    }
}
