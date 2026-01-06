package OOP;
abstract class Animal1{
    abstract void walk();
}
class Horse extends Animal1{
    public void walk(){
        System.out.println("Walks on 4 legs");
    }
}
class Hen extends Animal1
{
    public void walk(){
        System.out.println("Walks on only 2 legs");
    }
} 
public class apancol5 {
    public static void main(String[] args) {
        Horse h1 = new Horse();
        h1.walk();
        Hen h12 = new Hen();
        h12.walk();
    }
}
