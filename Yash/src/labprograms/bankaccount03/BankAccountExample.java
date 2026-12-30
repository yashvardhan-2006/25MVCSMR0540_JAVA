package labprograms.bankaccount03;

class BankAccount {

    private double balance;
    private String accountHolderName;

    public BankAccount(String accountHolderName, double balance) {
        this.accountHolderName = accountHolderName;
        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
        }
    }

    // Setter method
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("balance cannot be negative");
        }
    }

    // Getter method
    public double getBalance() {
        return balance;
    }

    public void display() {
        System.out.println(accountHolderName);
        System.out.println(balance);
    }
}


public class BankAccountExample {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount("Srija", 3000);
        System.out.println("Balance: " + b1.getBalance());

        b1.setBalance(-2000);
        System.out.println("Balance: " + b1.getBalance());

        b1.setBalance(0);
        b1.display();

    }
}