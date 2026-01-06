package OOP;
class calc{
    public void add(int a , int b){
        int c  = a+b;
        System.out.println("Adding A & B : "+c);
    }
    public void add(float a , float b){
        float c = a+b;
        System.out.println("Adding A & B : "+c);
    }
    public void add(double a , double b){
        double c  = a+b;
        System.out.println("Adding A & B : "+c);
    }
}
public class object3 {
    public static void main(String[] args) {
        calc c1 = new calc();
        c1.add(10.5, 20.5);
    }
}
