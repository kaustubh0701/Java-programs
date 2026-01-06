package Array;

import java.util.Scanner;

// import javax.swing.plaf.synth.SynthDesktopIconUI;

public class sumarray {
    public static void main(String[] args) {
        int[] arr =  new int[4];
        Scanner sc = new Scanner(System.in);
        int n = arr.length;
        int sum =  1;
        for(int i = 0; i<n;i++){
     
            arr[i] = sc.nextInt();
            sum = sum * arr[i];
        }
        System.out.print(sum+" ");
        

    }
}
