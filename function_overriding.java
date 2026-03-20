// Base class
class Animal {
    public void speak() {
        System.out.println("The animal makes a sound.");
    }
}

// Derived class
class Dog extends Animal {
    // Function Overriding - same method name, same signature, different behavior
    @Override
    public void speak() {
        System.out.println("The dog barks.");
    }
}

// Another derived class
class Cat extends Animal {
    @Override
    public void speak() {
        System.out.println("The cat meows.");
    }
}

public class TestPolymorphism {
    public static void main(String[] args) {
        Animal a1 = new Dog();  // Upcasting
        Animal a2 = new Cat();  // Upcasting

        // Function Overriding in action - method resolved at runtime
        a1.speak();  // Outputs: The dog barks.
        a2.speak();  // Outputs: The cat meows.
    }
}
