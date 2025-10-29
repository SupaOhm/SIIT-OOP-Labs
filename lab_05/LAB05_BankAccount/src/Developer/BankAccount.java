package Developer;

public class BankAccount {
	//Exercise 4: add properties 
	private String ownerName;
	String accountNumber;
	private double balance;
	public int numAccount = 0;

	public BankAccount(String ownerName, String accountNumber, double balance) {
		this.ownerName = ownerName;
		this.accountNumber = accountNumber;
		this.balance = balance;
		numAccount++;
	}

	public void deposit(double amount) {
		balance = balance + amount;
		System.out.println("Deposit: $" + amount);
	}

	protected void withdraw(double amount) {
		if (balance > amount) {
			balance = balance - amount;
			System.out.println("Withdraw: $" + amount);
		} else {
			System.out.println("Not enough balance!");
		}
	}

	void printInfo() {
		System.out.println(ownerName + "\t" + accountNumber + "\t" + balance);
	}

	// Exercise 4-b-2: access the encapsulated variables
	public double getBalance() {
		return balance;
	}
}






/*4-b It is unable to run because balance is a private visibility
4-c It is unable to run because accountNumber is a private visibility
5-a-1 balance is private visibility, can't be using outside the class
5-a-2 balance is private visibility, must use getBalance() instead
5-b-1 "printInfo()" is a default visibility method, it can't be using outside package
5-b-2 "withdraw" is a protected visibility method, it can't be using outside package
5-b-3 apply encapsulation by using getBalance()method instead of calling balance variable*/