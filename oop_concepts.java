// i. Class - This is a class called Animal (used for inheritance and abstraction)
abstract class Animal {
    // v. Encapsulation - Private field with public getter/setter
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    // Getter and Setter (encapsulation)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // vi. Abstraction - Abstract method (must be implemented by subclasses)
    public abstract void makeSound();

    // A normal method
    public void eat() {
        System.out.println(name + " is eating.");
    }
}

// iii. Inheritance - Dog is inheriting from Animal
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    // iv. Polymorphism - Method overriding (runtime polymorphism)
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof!");
    }
}

// iii. Inheritance - Cat is also inheriting from Animal
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    // iv. Polymorphism - Method overriding
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow!");
    }
}

// i. Class - This is the main class
public class Main {
    public static void main(String[] args) {

        // ii. Object - Creating objects of Dog and Cat classes
        Dog myDog = new Dog("Buddy");
        Cat myCat = new Cat("Whiskers");

        // Demonstrating encapsulation via setter
        myDog.setName("Rex"); // change dog name

        // iii. Inheritance - myDog and myCat inherit methods from Animal
        myDog.eat(); // from Animal
        myCat.eat();

        // iv. Polymorphism - same method makeSound() behaves differently
        myDog.makeSound();
        myCat.makeSound();

        // Demonstrating abstraction and encapsulation via getName()
        System.out.println("Dog's name: " + myDog.getName());
    }
}
