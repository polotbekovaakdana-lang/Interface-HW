package interfacee;

class SavingsAccount implements Account {
    private String accountNumber;
    private double balance;
    private double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.interestRate = interestRate;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void calculateInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }

    public void viewBalance() {
        System.out.println("Savings Balance: " + balance);
    }

    public void addBonusInterest() {
        balance += 50;
        System.out.println("Bonus interest added.");
    }
}