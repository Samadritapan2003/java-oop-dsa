// File: AbstractionDemo.java
abstract class Vehicle {
    abstract void start();
    void stop() {
        System.out.println("Vehicle stopped.");
    }
}

class Bike extends Vehicle {
    void start() {
        System.out.println("Bike started with a kick.");
    }
}

public class abstraction {
    public static void main(String[] args) {
        Vehicle v = new Bike();
        v.start();
        v.stop();
    }
}
