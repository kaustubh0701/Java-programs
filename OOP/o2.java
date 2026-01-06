package OOP;
class employee{
    private int eid;
    private String ename;
    private int eage;
    private String eaddress;
    // setter method
    public void seteid(int  eid){
        this.eid = eid;
    }

    public void setename(String ename){
        this.ename = ename;
    }
    public void seteage(int eage){
        this.eage = eage;
    }
    public void seteaddress(String eaddress){
        this.eaddress = eaddress;
    }
    //  getter method
    public int geteid(){
        return eid;
    }
    public String getename(){
        return ename;
    }
    public int geteage(){
        return eage;
    }
    public String geteaddress(){
        return eaddress;
    }


}

// import java.util.Scanner;

public class o2 {
    public static void main(String[] args) {
        employee e1 = new employee();
        e1.seteid(1);
        e1.setename("Kaustubh Joshi");
        e1.seteage(22);
        e1.seteaddress("Shastri Nagar");
        System.out.println("The eid is : "+e1.geteid());
        System.out.println("The eid is : "+e1.getename());
        System.out.println("The eid is : "+e1.geteage());
        System.out.println("The eid is : "+e1.geteaddress());
    }
}
