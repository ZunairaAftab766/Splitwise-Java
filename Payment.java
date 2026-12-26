// Ek single settlement payment (kisne kisko dena hai)
public class Payment {

    private String from;
    private String to;
    private double amount;

    public Payment(String from, String to, double amount) {
        this.from = from;
        this.to = to;
        this.amount = amount;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return from + " pays " + to + " Rs. " + String.format("%.2f", amount);
    }
}
