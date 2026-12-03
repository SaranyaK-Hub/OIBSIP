package atm;

public class Main {
public static void main(String[] args) {
	Account acc=new Account(
			"A101",
			"user01",
			"1234",
			"Saranya",
			5000);
	System.out.println("Account Holder: "+acc.getAccountHolder());
	System.out.println("Account ID: "+acc.getAccountId());
	System.out.println("Account Balance : "+acc.getBalance());
	System.out.println();
	System.out.println();
	
	
	Transaction t1=new Transaction("Deposit", 2000, "Cash deposited");
	System.out.println("Transaction type: "+t1.getType());
	System.out.println("Transaction Amount: "+t1.getAmount());
	System.out.println("Transaction Description: "+t1.getDescription());
	System.out.println();
	System.out.println();
	

	        Bank bank = new Bank();

	        Account a1 = new Account(
	            "A101", "user01", "1234", "Saranya", 5000
	        );

	        Account a2 = new Account(
	            "A102", "user02", "5678", "Priya", 2000
	        );

	        bank.addAccount(a1);
	        bank.addAccount(a2);

	        ATM atm=new ATM(bank);
	        atm.start();
	        bank.showTransactionHistoryById("A102");

	    }
}
