package AbstractMethodsAndClasses;

import java.util.*;

//1. Student Class - Model
class Student {
 int id;
 String name;
 int marks;
 
 Student(int id, String name, int marks) {
     this.id = id;
     this.name = name;
     this.marks = marks;
 }
 
 void display() {
     System.out.println("ID: " + id + " | Name: " + name + " | Marks: " + marks);
 }
}

//2. Main Class with CRUD + RBAC
public class StudentManagementSystem {
 static ArrayList<Student> students = new ArrayList<>(); // acts as database
 static Scanner sc = new Scanner(System.in);
 
 public static void main(String[] args) {
     // Dummy data
   students.add(new Student(101, "Riya", 95));
     students.add(new Student(102, "Aman", 88));
     students.add(new Student(103, "Arati", 96));
     
     System.out.println("=== Student Management System ===");
     System.out.print("Enter role - ADMIN or STUDENT: ");
     String role = sc.next().toUpperCase();
     
     if(role.equals("ADMIN")) {
         adminMenu();
     } else if(role.equals("STUDENT")) {
         studentMenu();
     } else {
         System.out.println("Invalid Role!");
     }
 }
 
 // 3. ADMIN - Can do all CRUD
 static void adminMenu() {
     while(true) {
         System.out.println("\n--- ADMIN MENU ---");
         System.out.println("1. Create Student");
         System.out.println("2. Read All Students");
         System.out.println("3. Update Student");
         System.out.println("4. Delete Student");
         System.out.println("5. Exit");
         System.out.print("Enter choice: ");
         int ch = sc.nextInt();
         
         switch(ch) {
             case 1: createStudent(); break; // C
             case 2: readAllStudents(); break; // R
             case 3: updateStudent(); break; // U
             case 4: deleteStudent(); break; // D
             case 5: System.exit(0);
             default: System.out.println("Invalid choice");
         }
     }
 }
 
 // 4. STUDENT - Can only READ own data
 static void studentMenu() {
     System.out.print("Enter your Student ID: ");
     int id = sc.nextInt();
     
     for(Student s : students) {
         if(s.id == id) {
             System.out.println("\n--- YOUR DETAILS ---");
             s.display(); // Only READ
             return;
         }
     }
     System.out.println("Student not found!");
 }
 
 // --- CRUD METHODS ---
 static void createStudent() { // CREATE
     System.out.print("Enter ID: ");
     int id = sc.nextInt();
     System.out.print("Enter Name: ");
     String name = sc.next();
     System.out.print("Enter Marks: ");
     int marks = sc.nextInt();
     students.add(new Student(id, name, marks));
     System.out.println("Student Added Successfully!");
 }
 
 static void readAllStudents() { // READ
     if(students.isEmpty()) {
         System.out.println("No students found");
         return;
     }
     for(Student s : students) {
         s.display();
     }
 }
 
 static void updateStudent() { // UPDATE
     System.out.print("Enter ID to update: ");
     int id = sc.nextInt();
     for(Student s : students) {
         if(s.id == id) {
             System.out.print("Enter new Name: ");
             s.name = sc.next();
             System.out.print("Enter new Marks: ");
             s.marks = sc.nextInt();
             System.out.println("Student Updated!");
             return;
         }
     }
     System.out.println("ID not found");
 }
 
 static void deleteStudent() { // DELETE
     System.out.print("Enter ID to delete: ");
     int id = sc.nextInt();
     for(int i=0; i<students.size(); i++) {
         if(students.get(i).id == id) {
             students.remove(i);
             System.out.println("Student Deleted!");
             return;
         }
     }
     System.out.println("ID not found");
 }
}
