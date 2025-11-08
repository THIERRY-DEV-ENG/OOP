import java.util.Scanner;

public class Bank {
    private String CreateAccount;
    private String accountNumber;
    private double balance;
    private StringBuilder transactionHistory;

    public Bank(String name, String number, double initialDeposit) {
        this.CreateAccount = name;
        this.accountNumber = number;
        this.balance = initialDeposit;
        this.transactionHistory = new StringBuilder();
        recordTransaction("Account created with initial deposit: " + initialDeposit);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            recordTransaction("Deposited: " + amount);
            System.out.println("Deposit successful. New balance: " + balance);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            recordTransaction("Withdrew: " + amount);
            System.out.println("Withdrawal successful. New balance: " + balance);
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    public void checkBalance() {
        System.out.println("Current balance: " + balance);
    }

    public void transferFunds(Bank recipient, double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            recipient.deposit(amount);
            recordTransaction("Transferred: " + amount + " to " + recipient.CreateAccount);
            System.out.println("Transfer successful. New balance: " + balance);
        } else {
            System.out.println("Invalid transfer amount.");
        }
    }

    public void calculateInterest(double interestRate) {
        double interest = balance * interestRate / 100;
        balance += interest;
        recordTransaction("Interest added: " + interest);
        System.out.println("Interest added. New balance: " + balance);
    }

    public void displayInfo() {
        System.out.println("Account Holder: " + CreateAccount);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
        System.out.println("Transaction History:\n" + transactionHistory);
    }

    public void applyFee(double fee) {
        if (balance >= fee) {
            balance -= fee;
            recordTransaction("Fee applied: " + fee);
            System.out.println("Fee applied. New balance: " + balance);
        } else {
            System.out.println("Insufficient balance to apply fee.");
        }
    }

    private void recordTransaction(String transaction) {
        transactionHistory.append(transaction).append("\n");
    }

    public void closeAccount() {
        recordTransaction("Account closed.");
        System.out.println("Account closed. Final balance: " + balance);

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Account Holder name: ");
        String name = scanner.nextLine();
        System.out.print("Enter account number: ");
        String number = scanner.nextLine();
        System.out.print("Enter initial deposit: ");
        double initialDeposit = scanner.nextDouble();

        Bank account = new Bank(name, number, initialDeposit);


        account.deposit(100);
        account.withdraw(50);
        account.checkBalance();
        account.calculateInterest(5);
        account.displayInfo();
        account.applyFee(10);
        account.closeAccount();


        scanner.close();
    }
}

