package OOP.Interface;
 interface Idemo{
    int x = 300;
}
public class i3 implements Idemo {
    public static void main(String[] args) {
        int x = 19;
        // System.out.println(x);
        // System.out.println(Idemo.x);
        System.out.println(i3.x);
    }
}
