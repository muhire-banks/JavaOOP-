package classes;

import classes.Shape;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Shape shape1 = new Shape();
int areaofAsquare = shape1.calculateArea(5);
int areaofArectangle=shape1.calculateArea(5,7);
double areaofAcircle = shape1.calculateArea(3.0);
Calculation calc = new Calculation();
Calculation1 clcl = new Calculation1();
int add1 = calc.add(5,4);
int add2 = clcl.add(5,4);

//System.out.println("the area of a square is :"+areaofAsquare);
//System.out.println("the area if a rectangle is: "+areaofArectangle);
//System.out.println("the area of a circle is :"+areaofAcircle);
	System.out.println("The addition from parent class:"+add1);
	System.out.println("The addition from child class:"+add2);
	}

}
