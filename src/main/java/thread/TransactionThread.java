package thread;

import service.AccountService;

public class TransactionThread extends Thread {

    private AccountService service;
    private int accNo;
    private double amount;

    public TransactionThread(AccountService service,
                             int accNo,
                             double amount) {
        this.service = service;
        this.accNo = accNo;
        this.amount = amount;
    }

    @Override
    public void run() {
        try {
            service.withdraw(accNo, amount);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

