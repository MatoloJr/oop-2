public class Person {
    // Attributes (Fields)
    String name;
    int age;

    // Constructor with parameters to initialize attributes
    public Person(String personName, int personAge) {
        name = personName;  // initialize name
        age = personAge;    // initialize age
    }

    // Method to display information
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // Main method
    public static void main(String[] args) {
        // Creating objects with constructor parameters
        Person person1 = new Person("Alice", 25);
        Person person2 = new Person("Bob", 30);

        // Display info
        person1.displayInfo();  // Output: Name: Alice, Age: 25
        person2.displayInfo();  // Output: Name: Bob, Age: 30
    }
}
