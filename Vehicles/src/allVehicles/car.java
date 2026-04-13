package allVehicles;

public class car extends vehicles {
	
	public void speed() {
		System.out.println("A car can move 10 miles per hour");
	}
	
	public void tyres() {
		tyres=4;
	}
	
	public void carTyres() {
		System.out.println("A car has " +tyres);
	}

}
