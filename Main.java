interface Account {
    // Abstract methods
    void deposit(double amount);
    void withdraw(double amount);

    // Static method
    static void aboutBank() {
        System.out.println("This is XYZ Bank - Reliable & Secure!");
    }
}

// Saving.java
class Saving implements Account {
    private double balance;

    public Saving(double initialDeposit) {
        balance = initialDeposit;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Saving Account: Deposited " + amount + ", New Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Saving Account: Withdrew " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Saving Account: Insufficient balance.");
        }
    }
}

// Current.java
class Current implements Account {
    private double balance;

    public Current(double initialDeposit) {
        balance = initialDeposit;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Current Account: Deposited " + amount + ", New Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Current Account: Withdrew " + amount + ", New Balance: " + balance);
        } else {
            System.out.println("Current Account: Insufficient balance.");
        }
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        // Call static method from interface
        Account.aboutBank();

        // Create Saving account
        Saving savingAccount = new Saving(5000.0);
        savingAccount.deposit(1200.0);
        savingAccount.withdraw(800.0);

        // Create Current account
        Current currentAccount = new Current(15000.0);
        currentAccount.deposit(2500.0);
        currentAccount.withdraw(16000.0);
    }
}
