// ClassExample.java
class Car {
    // Fields (attributes)
    String brand;
    String model;
    int year;

    // Constructor
    Car(String b, String m, int y) {
        brand = b;
        model = m;
        year = y;
    }

    // Method
    void displayInfo() {
        System.out.println("Car: " + brand + " " + model + " (" + year + ")");
    }
}

public class ClassExample {
    public static void main(String[] args) {
        // Creating objects from Car class
        Car car1 = new Car("Toyota", "Corolla", 2020);
        Car car2 = new Car("Honda", "Civic", 2021);

        // Calling methods
        car1.displayInfo();
        car2.displayInfo();
    }
}