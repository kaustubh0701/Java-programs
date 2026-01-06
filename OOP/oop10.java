package OOP;
class Animal{
    public void eat(){
        System.out.println("Animal is eating.......");
    }
    public void sleep(){
        System.out.println("Animal is Sleeping.....!");
    }
}
class Monkey extends Animal{
    public void eat(){
        System.out.println("Monkey steals and eat food");
    }
    public void sleep(){
        System.out.println("Monkey is sleeping.....!");
    }
}
class  Deer extends Animal{
    public void eat(){
        System.out.println("Deer graze and eats.......!");
    }
    public void sleep(){
        System.out.println("Deer is sleeping.....!");
    }
}
class Forest{
    public void allowAnimal(Animal animal){
        animal.eat();
        animal.sleep();
        System.out.println();
    }
}
public class oop10 {
    public static void main(String[] args) {
        Forest f = new Forest();
        f.allowAnimal(new Monkey());
        f.allowAnimal(new Deer());

}
}
