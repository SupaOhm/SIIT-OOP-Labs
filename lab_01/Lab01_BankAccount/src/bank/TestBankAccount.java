package bank;

public class TestBankAccount {
	public static void main(String[] args) {
		BankAccount bankaccount = new BankAccount("Wang","TaLu","Male","Actor","SIIT","000-000-0000",10);
		bankaccount.printInfo();
		bankaccount.person.Name="Supakorn";
		bankaccount.person.Surname="Prayongyam";
		bankaccount.person.Sex="Male";
		bankaccount.printInfo();
		bankaccount.deposit(15);
		bankaccount.printBalance();
		bankaccount.withdraw(5);
		bankaccount.printBalance();
		System.out.println("Balance = "+bankaccount.convertBalanceToTHB()+" million THB");
	}
}
