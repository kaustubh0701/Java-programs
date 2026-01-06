package Array;

import java.util.Scanner;

public class nega {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[4];
        int x  = n.length;
        for(int i = 0; i < x; i++ ){
            n[i] = sc.nextInt();
        }
        for(int i = 0 ;i<x;i++){
            if(n[i]<0){
                System.out.print(n[i]+" ");
            }
        }
    }
}
