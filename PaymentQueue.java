import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

// Queue use karke pending payments ko FIFO order mein manage karta hai
public class PaymentQueue {

    private Queue<Payment> pendingPayments;

    public PaymentQueue() {
        pendingPayments = new LinkedList<>();
    }

    public void addPayment(Payment payment) {
        pendingPayments.offer(payment);
    }

    // Front wali payment sirf dekhna, remove nahi karna
    public Payment getNextPayment() {
        return pendingPayments.peek();
    }

    // Front wali payment complete karke queue se nikaal dena
    public Payment completePayment() {
        return pendingPayments.poll();
    }

    public boolean isEmpty() {
        return pendingPayments.isEmpty();
    }

    public int getPendingCount() {
        return pendingPayments.size();
    }

    // GUI mein list dikhane ke liye - queue ko change kiye bina copy return karta hai
    public ArrayList<Payment> getAllPayments() {
        return new ArrayList<>(pendingPayments);
    }

    // Purana plan hata kar naya settlement banane ke liye
    public void clear() {
        pendingPayments.clear();
    }
}
