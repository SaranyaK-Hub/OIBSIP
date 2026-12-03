package atm;
import java.time.LocalDateTime;
public class Transaction {
private String type;
private double amount;
private String description;
private LocalDateTime dateTime;
public Transaction(String type, double amount, String description) {
	this.type=type;
	this.amount=amount;
	this.description=description;
	this.dateTime=LocalDateTime.now();
}
public String getType() {
	return type;
}
public double getAmount() {
	return amount;
}
public String getDescription() {
	return description;
}
public LocalDateTime getdateTime() {
	return dateTime;
}

}
