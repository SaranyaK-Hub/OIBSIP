package atm;
import java.util.ArrayList;
public class Bank {
private ArrayList<Account>accounts=new ArrayList<>();


public void addAccount(Account account) {
	accounts.add(account);
}
public Account findAccount(String accountId) {
	for(Account account : accounts) {
		if(account.getAccountId().equals(accountId)) {
			return account;
		}
	}
	return null;
}
public boolean transfer(String senderId, String receiverId, double amount) {

    Account sender = findAccount(senderId);
    Account receiver = findAccount(receiverId);

    if (sender == null) {
        System.out.println("Sender Account not found");
        return false;
    }
    
    if (senderId.equals(receiverId)) {
        System.out.println("Cannot transfer to same account");
        return false;
    }
    
    
if (receiver == null) {
    System.out.println("Reciver Account not found");
    return false;
}

    if (amount <= 0) {
        System.out.println("Invalid amount");
        return false;
    }

    if (sender.getBalance() < amount) {
        System.out.println("Insufficient Funds");
        return false;
    }

    sender.setBalance(sender.getBalance() - amount);
    receiver.setBalance(receiver.getBalance() + amount);
    sender.addTransaction(new Transaction("Transfer", amount, "Sent to " + receiverId));

    receiver.addTransaction(new Transaction("Received", amount, "Received from " + senderId));


    return true;
}
public Account authenticate(String userId, String pin) {

    for (Account account : accounts) {

        if (account.getUserId().equals(userId)
                && account.getPin().equals(pin)) {
            return account;
        }
    }

    return null;
}

public void deposit(String accountId, double amount) {

    Account account = findAccount(accountId);

    if (account == null) {
        System.out.println("Account not found!");
        return;
    }

    if (amount > 0) {
        account.setBalance(account.getBalance() + amount);
        account.addTransaction(new Transaction("Deposit", amount, "Cash deposited"));
        System.out.println("Deposit successful!");
    } else {
        System.out.println("Invalid deposit amount!");
    }
}


public void withdraw(String accountId, double amount) {

    Account account = findAccount(accountId);

    if (account == null) {
        System.out.println("Account not found!");
        return;
    }

    if (amount <= 0) {
        System.out.println("Invalid withdrawal amount!");
    }
    else if (account.getBalance() < amount) {
        System.out.println("Insufficient Funds!");
    }
    else {
        account.setBalance(account.getBalance() - amount);
        account.addTransaction(new Transaction("Withdrawal", amount, "Cash withdrawn"));
        System.out.println("Withdrawal successful!");
    }
    
    
}


public void showTransactionHistory(Account account) {

    if (account.getTransactions().isEmpty()) {
        System.out.println("No transactions found.");
        return;
    }

    System.out.println("===== TRANSACTION HISTORY =====");

    for (Transaction t : account.getTransactions()) {

        System.out.println("Type: " + t.getType());
        System.out.println("Amount: ₹" + t.getAmount());
        System.out.println("Description: " + t.getDescription());
        System.out.println("Date: " + t.getdateTime());

        System.out.println("---------------------------");
    }
}

public void showTransactionHistoryById(String accountId) {

    Account acc = findAccount(accountId);

    if (acc == null) {
        System.out.println("Account not found!");
        return;
    }

    showTransactionHistory(acc);
}
}