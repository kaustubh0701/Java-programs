package OOP;
class Area{
    public void area(){
        System.out.println("Display Area.......!");
    }

class Triangle extends Area{
    public void area(int l , int b){
        System.out.println(2*l+b);
    }
}
}
public class apancol3 {
    public static void main(String[] args) {
        Area a1 = new Area();
        a1.area();
        a1.area(1,2);
        Triangle t1 = new Triangle();

    }
}
