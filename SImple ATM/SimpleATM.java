

import java.util.Scanner;

public class SimpleATM {

    public static void withdraw(double balance, double amount) throws IllegalArgumentException {
        if (amount > balance) {
            throw new IllegalArgumentException("Not enough money in your account.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        balance -= amount;
        System.out.println("New balance: " + balance);
    }

    public static double deposit(double balance, double amount) throws IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        System.out.println("New balance: " + balance);
        return balance;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Enter your balance: ");
            double balance = scanner.nextDouble();
            System.out.println("Enter the amount to withdraw: ");
            double amount = scanner.nextDouble();
            withdraw(balance, amount);
        } catch (IllegalArgumentException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Something unexpected went wrong.");
        }
    }
}
