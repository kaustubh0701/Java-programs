package OOP;
class Student{
    public String name;
    public String address;
    public int age;
}
class Person extends Student{
    public int marks;
    public int grade;

    Person(String name, String address,int age, int marks, int grade){
        this.name = name;
        this.address = address;
        this.age = age;
        this.marks = marks;
        this.grade = grade;
    }
    public void disp(){
        System.out.println("Name is :"+name);
        System.out.println("Address is :"+address);
        System.out.println("Age is :"+age);
        System.out.println("Marks are :"+marks);
        System.out.println("Grade is :"+grade);
    }
}
public class object2 {
    public static void main(String[] args) {
        Person p1 = new Person("kaustubh Joshi", "Shastri Nagar", 21, 90, 1);
        p1.disp();
    }
}
