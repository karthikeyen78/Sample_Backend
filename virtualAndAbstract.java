class Animal {
   
    void makeSound() {
        System.out.println("Some sound");
    }
}

class Dog extends Animal {
   
    void makeSound() {
        System.out.println("Bark!");
    }
}

public class VirtualExample {
    public static void main(String[] args) {
        Animal generic = new Animal();
        Animal dog = new Dog();

        generic.makeSound(); // Output: Some sound
        dog.makeSound();     // Output: Bark!
    }
}





----------
abstract class Shape {
    // Abstract method: no body 

    abstract double getArea();
}

class Circle extends Shape {
    double radius = 5;

    double getArea() {
        return 3.14 * radius * radius;
    }
}

public class AbstractExample {
    public static void main(String[] args) {
    
        Shape circle = new Circle();

        System.out.println(circle.getArea()); 
    }
}