import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final String type;
    private final double amount;
    private final String details;
    private final String timestamp;

    public Transaction(String type, double amount , String details) {
        this.type = type;
        this.amount = amount;
        this.details = details;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.timestamp = LocalDateTime.now().format(formatter);
    }

    @Override
    public String toString() {
        return String.format("[%s] %-10s | %8.2f MAD | %s", timestamp, type, amount, details);
    }


}