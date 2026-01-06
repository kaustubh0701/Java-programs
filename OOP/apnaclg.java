package OOP;
class  Plane{
    public abstract void takeoff();
    public abstract void fly();
    public abstract void land();


    
}

class Cargo extends Plane{
    public void takeoff(){
        System.out.println("The plane is taking off........!");
    }
    public void fly(){
        System.out.println("The plane is about fly......!");
    }
    public void land(){
        System.out.println("Here is the landing of plane>>>>");
    }
}
public class apnaclg {
    public static void main(String[] args) {
        Cargo c1 = new Cargo();
        c1.takeoff();
        c1.fly();
        c1.land();
    }
    
}
