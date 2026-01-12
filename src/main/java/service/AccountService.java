package service;

import dao.AccountDAO;

public class AccountService {

    private AccountDAO dao = new AccountDAO();

    public synchronized void withdraw(int accNo, double amount)
            throws Exception {

        double balance = dao.getBalance(accNo);

        if (balance >= amount) {
            System.out.println(
                Thread.currentThread().getName()
                + " withdrawing " + amount);

            balance = balance - amount;
            dao.updateBalance(accNo, balance);

            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

