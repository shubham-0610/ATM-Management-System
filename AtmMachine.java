import java.util.Scanner;

class ATM {

    private int PIN = 2547;
    private float balance = 0.0f;

    Scanner input = new Scanner(System.in);

    // Check PIN
    public void checkPin() {

        while (true) {

            System.out.print("Enter PIN: ");
            int enteredPin = input.nextInt();

            if (enteredPin == PIN) {
                System.out.println("Login Successful....");
                menu();
                break;
            } else {
                System.out.println("Wrong PIN Try Again....");
            }
        }
    }


    // Menu
    public void menu() {

        int choice;

        do {

            System.out.println("\n----- ATM MENU -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    checkBalance();
                    break;

                case 2:
                    withdraw();
                    break;

                case 3:
                    deposit();
                    break;

                case 4:
                    System.out.println("Thank You ");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Option....");
            }

        } while (true);
    }

    // Balance
    public void checkBalance() {
        System.out.println("Current Balance: Rs " + balance);
    }


    // Withdraw
    public void withdraw() {

        System.out.print("Enter Amount: ");
        float amount = input.nextFloat();

        if (amount <= 0) {
            System.out.println("Invalid Amount....");
        }

        else if (amount > balance) {
            System.out.println("Insufficient Balance....");
        }

        else {
            balance = balance - amount;
            System.out.println("Withdraw Successful....");
        }
    }


    // Deposit
    public void deposit() {

        System.out.print("Enter Amount: ");
        float amount = input.nextFloat();

        if (amount <= 0) {
            System.out.println("Invalid Amount....");
        }

        else {
            balance += amount;
            System.out.println("Deposit Successful....");
        }
    }
}

public class AtmMachine {

    public static void main(String[] args) {

        ATM atm = new ATM();
        atm.checkPin();
    }
}


