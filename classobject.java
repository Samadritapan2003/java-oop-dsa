// File: ClassAndObjectDemo.java
class Car {
    String brand;
    int year;

    void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }
}

public class classobject {
    public static void main(String[] args) {
        Car car1 = new Car(); // object creation
        car1.brand = "Toyota";
        car1.year = 2020;

        Car car2 = new Car();
        car2.brand = "Honda";
        car2.year = 2018;

        car1.displayInfo();
        car2.displayInfo();
    }
}
