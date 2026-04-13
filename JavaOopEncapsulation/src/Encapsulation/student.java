package Encapsulation;

public class student extends human {
	
	String regNumber;
	
	public void canHaveReg(String regNum) {
		this.regNumber = regNum;
		System.out.println("the student with " +this.fingers+" Finger reg num is:" +this.regNumber);
	}

}
