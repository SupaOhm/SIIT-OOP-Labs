
public class FullTime extends Employee implements TaxPayer{
	double salary;
	String workPlace;

	FullTime(String name, String position, String workPlace, double salary) { 
		super(name,position);
		this.workPlace=workPlace;
		this.salary=salary;
	}
	
	void printWorkPlace() {
		System.out.println("Work at "+workPlace);
	}
	
	public double calculateMonthlyIncome() {
		return salary;
	}
		
	public double calculateYearLyIncome() {
		return salary*12;
	}

	public double calculateTax() {
		return calculateYearLyIncome()*super.calculateTaxRate(calculateYearLyIncome());
	}

	public void payTax() {
		System.out.println("Pay tax "+calculateTax());
	}
	
	public void printInfo() {
		printInfo();
		printWorkPlace();
		System.out.println("Yearly income is "+calculateYearLyIncome());
		payTax();
	}

}