public class Employee extends Person{
	String workplace;
	String position;
	double salary;
	
	Employee(String firstName, String lastName, int day, int month, int year, String workplace, String position, double salary){
		super(firstName, lastName, day, month, year);
		this.workplace=workplace;
		this.position=position;
		this.salary=salary;
	}
	
	void printInfo(){
		super.printInfo();
		System.out.println("Workplace: "+workplace);
		System.out.println("Position: "+position);
		System.out.println("Salary: "+salary);
	}
	
	void followRule(String rule){
		System.out.print(position+": ");
		super.name.printName();
		System.out.println("Followed: "+rule);
	}
}
