package Patterns.pattern2;

import java.util.Scanner;

import javax.swing.plaf.synth.SynthDesktopIconUI;

public class p12 {
    public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 1;i<=n;i++){
            for(int j = 0;j<=i;j++){
                if(j % 2 == 0){
                System.out.print(i+" ");
            }
        }
            System.out.println();
            sc.close();
        } 
	}
}
