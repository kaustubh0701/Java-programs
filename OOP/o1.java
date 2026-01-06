package OOP;

class student {
    private int roll_no;
    private String name;
    private String address;

    // Setter Method
    public void setRollno(int roll_no) {
        this.roll_no = roll_no;
    }

    public void setname(String name) {
        this.name = name;
    }

    public void setaddress(String address) {
        this.address = address;
    }

    // Getter Method
    public int getrollno() {
        return roll_no;
    }

    public String getname() {
        return name;
    }

    public String address() {
        return address;
    }
}

public class o1 {
    public static void main(String[] args) {
        student s1 = new student();
        s1.setRollno(26);
        s1.setname("Kaustubh Joshi");
        s1.setaddress("Shastri nagar , vanaz");
        System.out.println("My name is :" + s1.getname());
        System.out.println("Roll no for Kaustubh Joshi is : " + s1.getrollno());

        System.out.println(s1.address());
    }
}
