package Inheritance;

class Person {
    String firstName;
    String lastName;

    // Constructor
    Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Method to get first name
    public String getFirstName() {
        return firstName;
    }

    // Method to get last name
    public String getLastName() {
        return lastName;
    }
}

// Subclass
class Employee extends Person {
    int employeeId;
    String jobTitle;

    // Constructor
    Employee(String firstName, String lastName, int employeeId, String jobTitle) {
        super(firstName, lastName);
        this.employeeId = employeeId;
        this.jobTitle = jobTitle;
    }

    // Method to get employee ID
    public int getEmployeeId() {
        return employeeId;
    }

    // Overriding getLastName()
    @Override
    public String getLastName() {
        return lastName + " (" + jobTitle + ")";
    }
}



public class PersonDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp = new Employee("John", "Smith", 101, "Software Engineer");

        System.out.println("First Name: " + emp.getFirstName());
        System.out.println("Last Name: " + emp.getLastName());
        System.out.println("Employee ID: " + emp.getEmployeeId());

	}

}
