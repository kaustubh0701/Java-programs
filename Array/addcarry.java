package Array;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class addcarry {
    public static void main(String[] args) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(1);
        ans.add(2);
        ans.add(7);
        ans.add(9);
        // System.out.println(ans);
        int carry = 1;
        int n = ans.size();
        for(int i = n-1;i>=0;i--){
            if(ans.get(i)+carry <=9){
                ans.add(ans.get(i)+carry);
                carry = 0;

            }
            else{
                ans.add(0);
                carry  = 1;
            }
            if(carry == 1) ans.add(1);
            Collections.reverse(ans);
            // return ans;
            System.out.println(ans);
        }
    }
}
