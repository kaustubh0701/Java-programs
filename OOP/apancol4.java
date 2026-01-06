package OOP;
class Student2{
    private String password;

    public void setpassword(String pass){
        this.password = pass;
    }
    public String getpassword(){
        return this.password;
    }
}
public class apancol4 {
    public static void main(String[] args) {
        Student2 s1 = new Student2();
        s1.setpassword("kjoshi7620");
        System.out.println(s1.getpassword());
    }
}
