package Array;

// import javax.swing.plaf.synth.SynthDesktopIconUI;

public class segregate {
    public static void main(String[] args) {
        int arr[] = {0,1,0,0,1,0,1,0};
        int noofZeros = 0;
        int numberofOnes = 1;
        for(int ele : arr){
            if(ele == 0){ noofZeros++;
            }else {numberofOnes++;
            }
        }   
        for(int i = 0 ;i<noofZeros;i++){
           arr[i] = 0;
            }
            for(int i = noofZeros; i<arr.length;i++){
                arr[i] = 1;
            }
            for(int ele: arr){
                System.out.print(ele+" ");
            }
        }
        //
    }
