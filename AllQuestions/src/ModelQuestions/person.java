package ModelQuestions;

public class person {
	int age;
	int salary;
	String name;
	String hobby;
	
	public person( int age, String name,int salary){
		this.age=age;
		this.salary=salary;
		this.name=name;
	}
	
	 void display() {
		System.out.println("The name is " +name+ " age is " +age+ " salary is " +salary);
	}

}
