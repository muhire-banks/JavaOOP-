package SelfRevision;

public class constructor {
	String name;
	int age;
	String country;
	String dep;
	
	constructor(String name, int age,String country, String dep){
		this.age=age;
		this.name=name;
		
		this.country=country;
		this.dep=dep; 
		
	}
	
	void display() {
		System.out.println(name+" is "+age+" years old, he lives in "+country);
	}
	
	void dep() {
		System.out.println("The departement is "+dep);
	}

}
