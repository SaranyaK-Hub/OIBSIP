package atm;
import java.util.Scanner;
public class ATM {

	private Scanner scanner = new Scanner(System.in);
	private Bank bank;
	private Account account;
	public ATM(Bank bank) {
		this.bank=bank;
	}
	public boolean login(String userId, String pin) {

	    account = bank.authenticate(userId, pin);

	    if (account != null) {
	        System.out.println("Login successful!");
	        return true;
	    } else {
	        System.out.println("Invalid User ID or PIN!");
	        return false;
	    }
	}

	
	public void showMenu() {
		System.out.println("=======ATM MENU ==========");
		System.out.println("1.Transaction History");
		System.out.println("2.Withdraw Money");
		System.out.println("3.Deposite Money");

		System.out.println("4.Transfer Money");
		System.out.println("5.Quit");
	}
	public int getChoice() {
		System.out.print("ENter your choice: ");
		return scanner.nextInt();
	}
	
	public void handleChoice(int choice) {

	    switch (choice) {
	    case 1:
	    	bank.showTransactionHistory(account);
	        System.out.println("Account Holder: " + account.getAccountHolder());
	        System.out.println("Available Balance: ₹" + account.getBalance());
	        break;

	        case 2:{
	        	  System.out.print("Enter withdrawal amount: ");
		            double withdrawAmount = scanner.nextDouble();

		            bank.withdraw(account.getAccountId(), withdrawAmount);
		            break;
	        }

	        case 3:{
	        	System.out.print("Enter deposit amount: ");
	        	double depositAmount = scanner.nextDouble();
			bank.deposit(account.getAccountId(),depositAmount);
	            break;
	        }
	        case 4:{
	            System.out.println("Enter receiver Account ID: ");
	            String receiverId=scanner.next();
	            
	            System.out.print("enter transfer amount:");
	            double transferAmount=scanner.nextDouble();
	            bank.transfer(account.getAccountId(),receiverId,transferAmount);
	            break;
	        }
	        case 5:{
	        	System.out.println("Thank you for using our ATM!");
	        	break;
	
	        }
	    	
	        default:
	            System.out.println("Invalid choice!");
	      
	    }
	}
	public void start() {

		int attempts=0;
		while(attempts < 3) {
			   System.out.print("Enter User ID: ");
			    String userId = scanner.next();

			    System.out.print("Enter PIN: ");
			    String pin = scanner.next();
			
//login process goes here

	    if (login(userId, pin)) {

	        while (true) {
	            showMenu();

	            int choice = getChoice();

	            handleChoice(choice);

	            if (choice == 5) {
	                return;
	              //break to return 
	            }
	        }
	    }
	            else {
	            	attempts++;
	            	System.out.println("Incorrect Login!"+" "+" Attempts remaining:"+(3-attempts));	          
	            	}
	    
		}
	    System.out.println("Access denied! Too many incorrect attempts.");
	    }
		
	}







