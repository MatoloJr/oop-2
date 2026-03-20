public class Calculator {

    // Function Overloading - same method name with different parameter lists

    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("add(int, int): " + calc.add(5, 3));             // Outputs 8
        System.out.println("add(double, double): " + calc.add(5.5, 3.2));   // Outputs 8.7
        System.out.println("add(int, int, int): " + calc.add(1, 2, 3));     // Outputs 6
    }
}
