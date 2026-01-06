package OOP;
class Pen{
    String color;
    String type;

    public void writing(){
        System.out.println("Writing something using a pen");
    }

    public void printcolor(){
        System.out.println(this.color);
    }
    public void printtype(){
        System.out.println(this.type);
    }
    Pen(String color, String type){
        this.color = color;
        this.type = type;
    }
}
public class apnacol {
    public static void main(String[] args) {
        Pen p1 = new Pen("Blue","Ball-point");
        p1.printcolor();
        p1.printtype();
    }
}
