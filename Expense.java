import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

// Ek expense ki details store karta hai
public class Expense {

    private String description;
    private String paidBy;
    private double amount;
    private List<String> participants;
    private LocalDate date;

    private static final DateTimeFormatter DISPLAY_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy");

    public Expense(String description, String paidBy, double amount, List<String> participants) {
        this.description = description;
        this.paidBy = paidBy;
        this.amount = amount;
        this.participants = participants;
        this.date = LocalDate.now();
    }

    public String getDescription() {
        return description;
    }

    public String getPaidBy() {
        return paidBy;
    }

    public double getAmount() {
        return amount;
    }

    public List<String> getParticipants() {
        return participants;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getFormattedDate() {
        return date.format(DISPLAY_FORMAT);
    }

    // Har participant ka hissa (equal split)
    public double getShare() {
        if (participants.isEmpty()) {
            return 0;
        }
        return amount / participants.size();
    }

    @Override
    public String toString() {
        return paidBy + " paid Rs. " + String.format("%.2f", amount)
                + " for \"" + description + "\""
                + " on " + getFormattedDate()
                + " | Split among: " + participants
                + " | Each share: Rs. " + String.format("%.2f", getShare());
    }
}
