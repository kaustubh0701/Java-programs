package Array;

import java.util.ArrayList;

public class Arrayli
{
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(25);
        arr.add(20);
        arr.add(14);
        arr.add(22);
        // System.out.println(arr.get(1));
        // arr.set(0, 21);
        // // System.out.println(arr.get(0));

        // // for(int ele : arr){
        // //     System.out.print(ele+" ");
        // // }
        // arr.add(1, 100);
        int i = 0;
        int j = arr.size()-1;
        while(i<j){
            int temp = arr.get(i);
            arr.set(i, arr.get(j));
            arr.set(j, temp);
            i++;
            j--;
        }
        System.out.print(arr+" ");
    }
}
