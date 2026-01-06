package OOP.Abstraction;

    abstract class Animal {
        abstract void sayhello();
        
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

    class Bird extends Animal{
        public void sayhello(){
            System.out.println("Hi im a bird!");
        }
        
    }


public class Basics{
    public static void main(String[] args) {

        Animal a2 = new Bird();
         a2.sayhello();
         a2.setName("Kaustubh Joshi");
         a2.setAge(21);
         System.out.println("The age for bird is : "+ a2.getAge());
         System.out.println("The name is : "+a2.getName());

        // Animal a1 = new Bird();
        // a1.sayhello();
    }

}
