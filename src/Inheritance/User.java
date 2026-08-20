package Inheritance;

public class User {

    public String name;
    public String email;
    protected long mobileno;
    private String password;
    
    public User() {
    	System.out.println("User class constructor");
    }
    
    public User(String name,String email, long mobileno) {
    	this.name=name;
    	this.email=email;
    	this.mobileno=mobileno;
    }

    void showdetails() {
        System.out.println("Name      : " + name);
        System.out.println("Email     : " + email);
        System.out.println("Mobile No : " + mobileno);
        System.out.println("password:"+ password);
    }
}

    
class Student extends User {

        String course;
        
        Student(String name,String email,long mobileno,String course){
        	super(name,email,mobileno);
        	this.course=course;
        }
        
        Student(){
        	System.out.println("Studen class constructor");
        }
   

    public static void main(String[] args) {

        Student s1 = new Student("Arati","arati@gmail.com",352671894,"Java");

        //s1.name = "Arati";
        //s1.email = "aratibabar39@gmail.com";
        //s1.mobileno = 666666661L;
        //s1.course = "BCA";

        s1.showdetails();
    }
}