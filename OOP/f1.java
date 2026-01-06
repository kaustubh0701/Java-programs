package OOP;
class Personal{
    public String name;
    public int age;
    public float height;

    Personal(String name, int age, float height){
        this.name = name;
        this.age = age;
        this.height = height;
    }
    public void disp(){
        System.out.println(this.name);
        System.out.println(this.age);
        System.out.println(this.height);
    }
}

class Studental extends Personal{
    float marks;
    float avg;
    Studental(String name, int age, float height,float marks, float avg){
        super(name, age, avg);
        this.marks = marks;
        this.avg =  avg;
    }
    public void disp(){
            System.out.println(this.name);
            System.out.println(this.age);
            System.out.println(this.height);
        System.out.println(this.marks);
        System.out.println(this.avg);  
     
    }
}
public class f1 {
    public static void main(String[] args) {
        
    // Personal p1 = new Personal("kaustubh", 21, 5.7f);
    Studental s1 = new Studental("kaustubh",21,5.7f, 90f, 99.90f);
    s1.disp();
}
}
