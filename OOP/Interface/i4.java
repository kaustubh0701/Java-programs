package OOP.Interface;
 abstract class Human{
    private String name;
    private int age;

    public abstract void sayhello();

    public void setName(String name){
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
}
class kaus extends Human{
    public void sayhello(){
        System.out.println("Hi, myself kaustubh joshi ");
    }
    }


public class i4{
    public static void main(String[] args) {
      
        
    }
}
