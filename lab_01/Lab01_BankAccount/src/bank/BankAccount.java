package bank;

public class BankAccount {
	Person person = new Person(null, null, null, null, null);
	String accountNumber;
	double Balance;
	BankAccount(String Name,String Surname,String Sex,String Occupation,String Organization,String accountNumber,double Balance){	
		this.person.Name=Name;
		this.person.Surname=Surname;
		this.person.Sex=Sex;
		this.person.Occupation=Occupation;
		this.person.Organization=Organization;
		this.accountNumber=accountNumber;
		this.Balance=Balance;
	}
	void deposit(double x) {
		Balance+=x;
	}
	void withdraw(double x) {
		Balance-=x;
	}
	void printInfo() {
		person.printInfo();
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Balance: "+Balance);
	}
	void printBalance() {
		System.out.println("Balance = "+Balance+" million USD");
	}
	double convertBalanceToTHB(){
		return Balance*35.63;
	}
}
