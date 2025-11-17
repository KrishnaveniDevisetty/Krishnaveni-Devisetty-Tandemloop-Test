// Problem-1.java
import java.util.Scanner;

class Calculator {

    public double add(double a, double b) {
        return a + b;
    }

    public double subtract(double a, double b) {
        return a - b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero!");
            return 0;
        }
        return a / b;
    }
}

public class Problem1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter operation (+, -, *, /): ");
        String op = sc.next();

        double result = 0;

        switch (op) {
            case "+" -> result = calc.add(a, b);
            case "-" -> result = calc.subtract(a, b);
            case "*" -> result = calc.multiply(a, b);
            case "/" -> result = calc.divide(a, b);
            default -> System.out.println("Invalid operation!");
        }

        System.out.println("Result = " + result);
    }
}
