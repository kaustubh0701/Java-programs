package Array;

import java.util.Scanner;

// import javax.sound.midi.SysexMessage;

public class outin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int[] arr = {5,-2,1,5,6,7};
        // int n = arr.length;
        // for(int i = 0; i<n;i++){
        //     System.out.print(arr[i]+" ");
        // }
        int[] kaustubh = new int[4];
        for(int i = 0;i<kaustubh.length;i++){
            kaustubh[i] = sc.nextInt();
        }
        for(int i = 0;i<kaustubh.length;i++){
            System.out.print(2*kaustubh[i]+" ");
        }
    }
}
