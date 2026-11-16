public class Calculator {

    public static int add(int[] numbers) {
        int result = 0;
        for (int count = 0; count < numbers.length; count++) {
            result = result + numbers[count];
        }
        return result;
    }

    public static int subtract(int[] numbers) {
        if (numbers.length == 0) {
            return 0;
        }
        int result = numbers[0];
        for (int count = 1; count < numbers.length; count++) {
            result = result - numbers[count];
        }
        return result;
    }

    public static int multiply(int[] numbers) {
        if (numbers.length == 0) {
            return 0;
        }
        int result = 1;
        for (int count = 0; count < numbers.length; count++) {
            result = result * numbers[count];
        }
        return result;
    }

    public static int divide(int[] numbers) {
        if (numbers.length == 0) {
            return 0;
        }
        int result = numbers[0];
        for (int count = 1; count < numbers.length; count++) {
            if (numbers[count] == 0) {
                System.out.println("Cannot divide by zero.");
                return 0;
            }
            result = result / numbers[count];
        }
        return result;
    }

    public static int modulus(int[] numbers) {
        if (numbers.length == 0) {
            return 0;
        }
        int result = numbers[0];
        for (int count = 1; count < numbers.length; count++) {
            if (numbers[count] == 0) {
                System.out.println("Cannot divide by zero.");
                return 0;
            }
            result = result % numbers[count];
        }
        return result;
    }

    public static int power(int number1, int number2) {
        if (number2 < 0) {
            System.out.println("Negative exponent is not supported.");
            return 0;
        }
        int result = 1;
        for (int count = 0; count < number2; count++) {
            result = result * number1;
        }
        return result;
    }

    public static int square(int number1) {
        int result = number1 * number1;
        return result;
    }

    public static int cube(int number1) {
        int result = number1 * number1 * number1;
        return result;
    }

    public static int squareRoot(int number1) {
        if (number1 < 0) {
            System.out.println("Cannot find square root of a negative number.");
            return 0;
        }
        int result = 0;
        for (int count = 1; count <= number1; count++) {
            if (count * count <= number1) {
                result = count;
            }
        }
        return result;
    }

    public static int factorial(int number1) {
        if (number1 < 0) {
            System.out.println("Cannot find factorial of a negative number.");
            return 0;
        }
        int result = 1;
        for (int count = 1; count <= number1; count++) {
            result = result * count;
        }
        return result;
    }

    public static int percentage(int number1, int number2) {
        int result = (number1 * number2) / 100;
        return result;
    }

    public static int average(int[] numbers) {
        if (numbers.length == 0) {
            return 0;
        }
        int result = add(numbers) / numbers.length;
        return result;
    }
}
