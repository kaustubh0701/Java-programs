package OOP;
class student{
    public String name;
    public String address;
    public int age;
}
class person extends student{
    public int marks;
    public int grade;

    person(String name, String address,int age, int marks, int grade){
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
public class o4 {
    public static void main(String[] args) {
        person person = new person("kaustubh Johsi", "Shastri Nagar", 21, 90, 1);
        person.disp();
    }
}
