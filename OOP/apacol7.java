package OOP;
class Parent1{
    public void property(){
        System.out.print("Money"+"Gold"+"Property");
    }
    public void marry(){
        System.out.println("Relatives girl>>>");
    }}
class Child12 extends Parent1{
    public void marry(){
        System.out.println("Choose on my own >>>>");
    }
}
public class apacol7 {
    public static void main(String[] args) {
        Child12 c1 = new Child12();
        c1.marry();
        c1.property();
    }
}
