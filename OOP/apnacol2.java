package OOP;
class Student1{
    String name;
    int age;

    // public void printname(String name){
    //     this.name = name;
    // }
    // public void printage(int age){
    //     this.age = age;
    // }
    public void provideinfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
    Student1(Student1 s2){
        this.name = s2.name;
        this.age = s2.age;
    }
    Student1(){
         
    }
}
public class apnacol2 {
    public static void main(String[] args) {
        Student1 s1 = new Student1();
        s1.name = "Kaustubh Joshi";
        s1.age = 22;
        // s1.provideinfo();
        Student1 s2 = new Student1(s1);
        s2.provideinfo();

    }
}
