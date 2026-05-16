import java.util.Scanner;


// WELCOME TO MY SIMPLE CALCULATOR PROJECT, HAVE FUN!!!
class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Type the 1st number:");
        double number1 = sc.nextDouble();

        System.out.println("Type the 2nd number:");
        double number2 = sc.nextDouble();

        System.out.println("Chose one operator for the calc:\n" +
                "| +(Sum) | -(Subtract) | *(Multiply) | /(Divide) |");
        String chose = sc.next();

        switch (chose) {
            case "+":
                System.out.println("Result: " + (number1 + number2));
                break;
            case "-":
                System.out.println("Result: " + (number1 - number2));
                break:
            case "*":
                System.out.println("Result: " + (number1 * number2));
                break;
            case "/":
                if (number2 != 0) {
                    System.out.println("Result: " + (number1 / number2));
                    break;
                } else if (number1 == 0) {
                    System.out.println("Division by zero are can't be done!");
                    break;
                } else if (number2 == 0) {
                    System.out.println("Division by zero are can't be done!");
                }
            default:
                System.out.printf("Invalid operator.");
                break;
        }
        sc.close();
    }
}