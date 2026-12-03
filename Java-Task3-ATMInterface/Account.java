package atm;
import java.util.ArrayList;
public class Account {
private String accountId;
private String userId;
private String pin;
private String accountHolder;
private double balance;
private ArrayList<Transaction> transactions = new ArrayList<>();

public Account(String accountId, String userId, String pin, String accountHolder, double balance) {
	this.accountId=accountId;
	this.userId=userId;
	this.pin=pin;
	this.accountHolder=accountHolder;
	this.balance=balance;
}
public String getAccountId() {
	return accountId;
}
public String getUserId() {
	return userId;
}
public String getPin() {
	return pin;
}
public String getAccountHolder() {
	return accountHolder;
}
public double getBalance() {
	return balance;
}
public void setBalance(double balance) {
	this.balance=balance;
}
public void addTransaction(Transaction t) {
    transactions.add(t);
}
public ArrayList<Transaction> getTransactions() {
    return transactions;
}
}