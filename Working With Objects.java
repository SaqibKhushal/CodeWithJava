// ObjectExample.java
class Student {
    // Fields
    String name;
    int rollNo;
    double marks;

    // Method to set student details
    void setDetails(String n, int r, double m) {
        name = n;
        rollNo = r;
        marks = m;
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + marks);
        System.out.println("-----------------");
    }
}

public class ObjectExample {
    public static void main(String[] args) {
        // Creating objects of Student class
        Student s1 = new Student();
        Student s2 = new Student();

        // Setting values for objects
        s1.setDetails("Ali", 101, 88.5);
        s2.setDetails("Sara", 102, 92.0);

        // Displaying values
        s1.displayDetails();
        s2.displayDetails();
    }
}