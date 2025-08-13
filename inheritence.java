// File: InheritanceDemo.java
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks.");
    }
}

public class inheritence {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat(); // from parent class
        d.bark(); // from child class
    }
}
