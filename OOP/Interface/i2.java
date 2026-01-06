package OOP.Interface;
interface Icalculator{
    void add(int a, int b);
    void sub(int a, int b);
}
interface AdvanceCalculator extends Icalculator{
    void mul(int a, int b);
    void div(int a, int b);
}


class CalculImpl  implements AdvanceCalculator{
    public void add(int a, int b){
        System.out.println("Sumation is :"+(a+b));
    }
    public void sub(int a, int b){
        System.out.println("Sub is :"+(a-b));
    }
    public void mul(int a, int b){
        System.out.println("Multiplication is : "+(a*b));
    }
    public void div(int a, int b){
        System.out.println("The divide is :"+(a/b));
    }
    
    
}

public class i2 {
    public static void main(String[] args) {
        CalculImpl c1 = new CalculImpl();
        c1.add(10,20 );
        c1.mul(10, 20);
        
    }
}
