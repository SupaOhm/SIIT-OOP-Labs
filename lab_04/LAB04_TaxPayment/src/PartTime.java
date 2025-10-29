
public class PartTime extends Employee implements TaxPayer {
	String workPlace;
	int numHrPerWeek;
	double hourlyRate;

	PartTime(String name, String position, String workPlace, int numHrPerWeek, double hourlyRate) { 
		super(name,position);
		this.workPlace=workPlace;
		this.numHrPerWeek=numHrPerWeek;
		this.hourlyRate=hourlyRate;
	}
	
	void printWorkPlace() {
		System.out.println("Work at "+workPlace);
	}
	
	double calculateMonthlyIncome() {
		return numHrPerWeek*hourlyRate*4;
	}
	
	public double calculateYearLyIncome() {
		return 12*calculateMonthlyIncome();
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