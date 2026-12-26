import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

// Ek COMPLETED payment ka permanent record (Payment sirf "pending plan" hoti
// hai, jab wo complete ho jati hai to yahan Transaction ban kar history mein save hoti hai)
public class Transaction {

    private String from;
    private String to;
    private double amount;
    private LocalDate date;

    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy");

    public Transaction(String from, String to, double amount) {
        this.from = from;
        this.to = to;
        this.amount = amount;
        this.date = LocalDate.now();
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

    public String getFormattedDate() {
        return date.format(DISPLAY_FORMAT);
    }

    @Override
    public String toString() {
        return from + " paid " + to + " Rs. " + String.format("%.2f", amount)
                + " on " + getFormattedDate();
    }
}
