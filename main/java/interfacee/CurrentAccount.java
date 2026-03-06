package interfacee;

class CurrentAccount implements Account {
    private String accountNumber;
    private double balance;
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.overdraftLimit = overdraftLimit;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded.");
        }
    }

    public void calculateInterest() {
        System.out.println("Current accounts do not earn interest.");
    }

    public void viewBalance() {
        System.out.println("Current Balance: " + balance);
    }

    public void useOverdraft(double amount) {
        if (amount <= overdraftLimit) {
            balance -= amount;
            System.out.println("Overdraft used: " + amount);
        }
    }
}