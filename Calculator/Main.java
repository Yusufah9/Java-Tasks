import java.util.Scanner;

public class Main {

    public static int[] getNumbers(Scanner scanner) {
        System.out.print("How many numbers: ");
        int totalNumbers = scanner.nextInt();

        if (totalNumbers <= 0) {
            System.out.println("Please enter at least 1 number.");
            return new int[0];
        }

        int[] numbers = new int[totalNumbers];
        for (int count = 0; count < totalNumbers; count++) {
            System.out.print("Enter number " + (count + 1) + ": ");
            numbers[count] = scanner.nextInt();
        }
        return numbers;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int userInput = 0;

        while (userInput != -1) {
            System.out.println("\n--- Scientific Calculator ---");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Modulus");
            System.out.println("6. Power");
            System.out.println("7. Square");
            System.out.println("8. Square Root");
            System.out.println("9. Factorial");
            System.out.println("10. Cube");
            System.out.println("11. Percentage");
            System.out.println("12. Average");
            System.out.println("-1. Exit");
            System.out.print("Choose an operation: ");

            userInput = scanner.nextInt();
            int number1 = 0;
            int number2 = 0;

            switch (userInput) {
                case -1:
                    System.out.println("Exiting calculator. Goodbye!");
                    break;
                case 1:
                    int[] addNumbers = getNumbers(scanner);
                    if (addNumbers.length > 0) {
                        int addResult = Calculator.add(addNumbers);
                        System.out.println("Result: " + addResult);
                    }
                    break;
                case 2:
                    int[] subtractNumbers = getNumbers(scanner);
                    if (subtractNumbers.length > 0) {
                        int subtractResult = Calculator.subtract(subtractNumbers);
                        System.out.println("Result: " + subtractResult);
                    }
                    break;
                case 3:
                    int[] multiplyNumbers = getNumbers(scanner);
                    if (multiplyNumbers.length > 0) {
                        int multiplyResult = Calculator.multiply(multiplyNumbers);
                        System.out.println("Result: " + multiplyResult);
                    }
                    break;
                case 4:
                    int[] divideNumbers = getNumbers(scanner);
                    if (divideNumbers.length > 0) {
                        int divideResult = Calculator.divide(divideNumbers);
                        System.out.println("Result: " + divideResult);
                    }
                    break;
                case 5:
                    int[] modulusNumbers = getNumbers(scanner);
                    if (modulusNumbers.length > 0) {
                        int modulusResult = Calculator.modulus(modulusNumbers);
                        System.out.println("Result: " + modulusResult);
                    }
                    break;
                case 6:
                    System.out.print("Enter first number: ");
                    number1 = scanner.nextInt();
                    System.out.print("Enter second number: ");
                    number2 = scanner.nextInt();
                    int powerResult = Calculator.power(number1, number2);
                    System.out.println("Result: " + powerResult);
                    break;
                case 7:
                    System.out.print("Enter a number: ");
                    number1 = scanner.nextInt();
                    int squareResult = Calculator.square(number1);
                    System.out.println("Result: " + squareResult);
                    break;
                case 8:
                    System.out.print("Enter a number: ");
                    number1 = scanner.nextInt();
                    int rootResult = Calculator.squareRoot(number1);
                    System.out.println("Result: " + rootResult);
                    break;
                case 9:
                    System.out.print("Enter a number: ");
                    number1 = scanner.nextInt();
                    int factorialResult = Calculator.factorial(number1);
                    System.out.println("Result: " + factorialResult);
                    break;
                case 10:
                    System.out.print("Enter a number: ");
                    number1 = scanner.nextInt();
                    int cubeResult = Calculator.cube(number1);
                    System.out.println("Result: " + cubeResult);
                    break;
                case 11:
                    System.out.print("Enter first number: ");
                    number1 = scanner.nextInt();
                    System.out.print("Enter second number: ");
                    number2 = scanner.nextInt();
                    int percentageResult = Calculator.percentage(number1, number2);
                    System.out.println("Result: " + percentageResult);
                    break;
                case 12:
                    int[] averageNumbers = getNumbers(scanner);
                    if (averageNumbers.length > 0) {
                        int averageResult = Calculator.average(averageNumbers);
                        System.out.println("Result: " + averageResult);
                    }
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
}
