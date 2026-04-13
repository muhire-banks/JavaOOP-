package Encapsulation;

public class human {
	private int teeth;
	protected int fingers=10;
	public int getTeeth() {
		return teeth;
		uuu
	}
	
	public void setTeeth(int teeth) {
		this.teeth = teeth;
	}
	


	private void canHaveTeeth() {
		System.out.println("Only human can have "+getTeeth()+" teeth");
	}
	
	public void humanTeeth() {
		canHaveTeeth();
	}
	
	

}
