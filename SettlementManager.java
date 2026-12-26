import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

// BalanceManager ke balances dekh kar minimum payments create karta hai
public class SettlementManager {

    private BalanceManager balanceManager;
    private PaymentQueue paymentQueue;

    public SettlementManager(BalanceManager balanceManager, PaymentQueue paymentQueue) {
        this.balanceManager = balanceManager;
        this.paymentQueue = paymentQueue;
    }

    public void createSettlement() {

        // Purana pending plan hata dein - warna dobara calculate karne par
        // wahi payments duplicate ho kar add ho jayengi
        paymentQueue.clear();

        ArrayList<String> debtors = new ArrayList<>();
        ArrayList<String> creditors = new ArrayList<>();

        HashMap<String, Double> balances = balanceManager.getBalances();

        // Negative balance = paisay dene hain, positive = paisay lene hain
        for (Map.Entry<String, Double> entry : balances.entrySet()) {
            String name = entry.getKey();
            double balance = entry.getValue();

            if (balance < -0.01) {
                debtors.add(name);
            } else if (balance > 0.01) {
                creditors.add(name);
            }
        }

        // Real balanceManager ko turant touch nahi karna - is liye ek local
        // "remaining credit" map rakhte hain, taake agar 2 debtors ek hi
        // creditor ko pay kar rahe hon to hisaab phir bhi sahi rahe.
        HashMap<String, Double> remainingCredit = new HashMap<>();
        for (String creditor : creditors) {
            remainingCredit.put(creditor, balanceManager.getBalance(creditor));
        }

        for (String debtor : debtors) {

            double debt = Math.abs(balanceManager.getBalance(debtor));

            for (String creditor : creditors) {

                if (debt <= 0.01) {
                    break;
                }

                double credit = remainingCredit.get(creditor);

                if (credit <= 0.01) {
                    continue;
                }

                double amount = Math.min(debt, credit);

                Payment payment = new Payment(debtor, creditor, amount);
                paymentQueue.addPayment(payment);

                // Note: asal balanceManager yahan update NAHI hota - jab tak
                // payment "Complete Next Payment" se actual mein complete na
                // ho, debtor/creditor ka balance owe/receive hi dikhega.
                remainingCredit.put(creditor, credit - amount);
                debt -= amount;
            }
        }
    }
}
