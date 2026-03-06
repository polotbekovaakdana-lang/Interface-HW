package interfacee;

import java.util.ArrayList;

class Bank {
    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account added to bank.");
    }

    public void showAccounts() {
        for (Account acc : accounts) {
            acc.viewBalance();
        }
    }
}