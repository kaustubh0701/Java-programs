package OOP.Interface;
interface Icalculator{
    void sub(int a , int b);
    void add(int a , int b);
}
 class CalculatorImpl implements Icalculator{
    public void add(int a, int b){
        System.out.println("The sum is : "+(a+b));
    }
    public void sub(int a , int b){
        System.out.println("The sub is:"+(a-b));
    }
}
public class i1 {
    public static void main(String[] args) {
        CalculatorImpl c1 = new CalculatorImpl();
        c1.add(10, 20); 
    }
}
