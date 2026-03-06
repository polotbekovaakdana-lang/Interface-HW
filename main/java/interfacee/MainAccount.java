package interfacee;

public class MainAccount {
    static void main(String[] args) {

        Bank bank = new Bank();

        SavingsAccount sa = new SavingsAccount("SA101", 1000, 5);
        CurrentAccount ca = new CurrentAccount("CA201", 2000, 500);

        bank.addAccount(sa);
        bank.addAccount(ca);

        sa.deposit(500);
        sa.calculateInterest();
        sa.viewBalance();

        ca.withdraw(2200);
        ca.viewBalance();

        bank.showAccounts();
    }
}