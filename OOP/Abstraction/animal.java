package OOP.Abstraction;

 abstract class animal {
    public abstract void sayhello();
     
    private String name;
    private int age;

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


public class Basics{
    
}
