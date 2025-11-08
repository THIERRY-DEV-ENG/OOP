import java.util.*;

public class BankSystem {


    static String accountHolderName;
    static String accountNumber;
    static double balance;
    static ArrayList<String> transactions = new ArrayList<>();

    static Scanner input = new Scanner(System.in);


    public static String readValidName(String prompt) {

        while (true) {
            System.out.print(prompt);
            String name = input.nextLine();
            if (name.matches("[a-zA-Z ]+")) {
                return name;
            } else {
                System.out.println(" Invalid name. Only letters and spaces are allowed.");
            }
        }
    }

    public static double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                if (value >= 0) {
                    return value;
                } else {
                    System.out.println(" Amount must be ≥ 0.");
                }
            } else {
                System.out.println(" Invalid input. Please enter a number.");
                input.next();
            }
        }
    }


    public static void createAccount() {
        accountHolderName = readValidName("Enter account holder name: ");
        System.out.print("Enter account number: ");
        accountNumber = input.nextLine();

        balance = readPositiveDouble("Enter initial deposit: ");
        transactions.add(" Account created with initial deposit: " + balance);
        System.out.println(" Account successfully created!\n");
    }

    public static void deposit() {
        double amount = readPositiveDouble("Enter deposit amount: ");
        balance += amount;
        transactions.add("Deposited: " + amount);
        System.out.println(" Deposit successful!");
    }

    public static void withdraw() {
        double amount = readPositiveDouble("Enter withdrawal amount: ");
        if (amount > balance) {
            System.out.println(" Insufficient balance.");
        } else {
            balance -= amount;
            transactions.add("Withdrew: " + amount);
            System.out.println("Withdrawal successful!");
        }
    }

    public static void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public static void transferFunds() {
        input.nextLine();
        System.out.print("Enter recipient account number: ");
        String recipient = input.nextLine();

        double amount = readPositiveDouble("Enter amount to transfer: ");
        if (amount > balance) {
            System.out.println(" Not enough balance to transfer.");
        } else {
            balance -= amount;
            transactions.add("Transferred " + amount + " to account " + recipient);
            System.out.println("Transfer successful!");
        }
    }

    public static void calculateInterest() {
        double rate = 0.05;
        double interest = balance * rate;
        balance += interest;
        transactions.add("Interest added: " + interest);
        System.out.println("Interest of " + interest + " added.");
    }

    public static void displayAccountInfo() {
        System.out.println("\n---  Account Info ---");
        System.out.println("Holder Name: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public static void applyFee() {
        double fee = 500;
        if (balance >= fee) {
            balance -= fee;
            transactions.add("Service fee deducted: " + fee);
            System.out.println(" Monthly fee applied.");
        } else {
            System.out.println("Not enough balance to apply fee.");
        }
    }

    public static void transactionHistory() {
        System.out.println("\n--- Transaction History ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions recorded.");
        } else {
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }

    public static void closeAccount() {
        input.nextLine();
        System.out.print("Do you want to close the account? (yes/no): ");
        String confirm = input.nextLine();

        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println("Account closed. Final balance was: " + balance);
            transactions.add("Account closed. Final balance: " + balance);
            accountHolderName = null;
            accountNumber = null;
            balance = 0;
            transactions.clear();
        } else {
            System.out.println("Account not closed.");
        }
    }


    public static void main(String[] args) {
        System.out.println(" Welcome to Simple Bank Management System");
        createAccount();

        boolean running = true;
        while (running) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer Funds");
            System.out.println("4. Calculate Interest");
            System.out.println("5. Apply Monthly Fee");
            System.out.println("6. Check Balance");
            System.out.println("7. Display Account Info");
            System.out.println("8. Transaction History");
            System.out.println("9. Close Account");
            System.out.println("0. Exit");
            System.out.print("Select option: ");

            if (input.hasNextInt()) {
                int choice = input.nextInt();
                switch (choice) {
                    case 1: deposit(); break;
                    case 2: withdraw(); break;
                    case 3: transferFunds(); break;
                    case 4: calculateInterest(); break;
                    case 5: applyFee(); break;
                    case 6: checkBalance(); break;
                    case 7: displayAccountInfo(); break;
                    case 8: transactionHistory(); break;
                    case 9: closeAccount(); break;
                    case 0:
                        System.out.println(" Thank you for using the system. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println(" Invalid option. Enter 0–9.");
                }
            } else {
                System.out.println(" Invalid input. Please enter a number.");
                input.next();
            }
        }
    }
}
=