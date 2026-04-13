package Encapsulation;

public class main {

	public static void main(String[] args) {
		student st1= new student();
		human hum = new human();
//		hum.teeth = 32;
		hum.setTeeth(32);
		
		st1.canHaveReg("25/28162INES");
		st1.humanTeeth();
		hum.humanTeeth();


	}

}
