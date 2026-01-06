package Patterns.pattern2;

import java.util.Scanner;

// import javax.swing.plaf.synth.SynthSplitPaneUI;

public class cmp5 {
  public static void main (String[] args) throws java.lang.Exception
	{
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i =1;i<=n;i++)
        {
            for(int j = 1;j<=n-i+1;j++){
                System.out.print(j+" ");
            }
            System.out.println();
            sc.close();
        }
	}
}
