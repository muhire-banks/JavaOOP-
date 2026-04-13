package allVehicles;

public class plane extends vehicles {
	private int wings;
	private void canFly(int wings) {
		this.wings = wings;
		System.out.println("The plane can fly with "+this.wings+" wings");
	}
	
	public void speed() {
		System.out.println("a plane can fly at 8 miles per minutes");
	}
	
	public void planeTyres() {
		tyres=6;
	}
	
	public void tyres() {
		System.out.println("A plane has " +tyres);
	}

}
