import service.AccountService;
import thread.TransactionThread;

public class MainApp {

    public static void main(String[] args) {

        AccountService service = new AccountService();

        TransactionThread t1 =
            new TransactionThread(service, 101, 500);
        TransactionThread t2 =
            new TransactionThread(service, 101, 700);

        t1.setName("User-1");
        t2.setName("User-2");

        t1.start();
        t2.start();
    }
}

