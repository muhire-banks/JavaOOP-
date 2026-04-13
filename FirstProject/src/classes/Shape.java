package classes;

public class Shape {
	
	public int calculateArea(int side) {
		return side *side;

}
	public int calculateArea(int width,int length) {
		return width * length;
	}
	public double calculateArea(double radius) {
		return(radius *radius *22)/7;
	}
}
