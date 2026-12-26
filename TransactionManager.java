import java.util.ArrayList;

// ArrayList use karke saari COMPLETE ho chuki payments ki history rakhta hai
public class TransactionManager {

    private ArrayList<Transaction> transactions;

    public TransactionManager() {
        transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }
}
