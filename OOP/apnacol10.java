package OOP;
class Plane{
    public void takeoff(){
        System.out.println("Plane takeoff");
    }
    public void fly(){
        System.out.println("Plane is flying......");
    }
    public void land(){
        System.out.println("Plane is landing.....");
    }
}
class Passenger extends Plane{
    @Override 
    public void takeoff(){
        System.out.println("Passenger-Plane takeoff");
    }
    public void fly(){
        System.out.println("Passenger-Plane is flying......");
    }
    public void land(){
        System.out.println("Passneger-Plane is landing.....");
    }
}
class Fighter extends Plane{
    public void takeoff(){
        System.out.println("Fighter-Plane takeoff");
    }
    public void fly(){
        System.out.println("Fighter-Plane is flying......");
    }
    public void land(){
        System.out.println("Fighter-Plane is landing.....");
    }
}
public class apnacol10 {
    public static void main(String[] args) {
         
    }
}
