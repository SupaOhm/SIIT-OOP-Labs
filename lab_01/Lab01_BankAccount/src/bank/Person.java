package bank;

public class Person {
	String Name,Surname,Sex,Occupation,Organization;
	Person(String Name,String Surname,String Sex,String Occupation,String Organization){	
		this.Name=Name;
		this.Surname=Surname;
		this.Sex=Sex;
		this.Occupation=Occupation;
		this.Organization=Organization;
	}
	void printInfo(){
		System.out.println("Name: "+ Name);
		System.out.println("Surname: "+ Surname);
		System.out.println("Sex: "+ Sex);
		System.out.println("Occupation: "+ Occupation);
		System.out.println("Organization: "+ Organization);
	}
}
