
public class main{
			public static int returnSum(int a, int b) {
				return a+b;
				
			}


public static int multi(int a,int b) {
	
	return a*b;
}	

public static int div(int a, int b) {
	return a/b;
}
public static int sub(int a, int b) {
	
	return a-b;
}


	public static void main(String[] args) {
		int x=7;
		int y=4;
		int result= returnSum(x,y);
		System.out.println("the sum of "+x+" and "+y+" is "+result);
		
		int diff=multi(x,y);
		System.out.println("the product  of " +x+ " and " +y+ " is " +diff);
		int div= div(x,y);
		System.out.println("The diff is " +x+ " and " +y+ " is " +div);
	
		int subtract=sub(x,y);
		System.out.println("The sub of " +x+ " and " +y+ " is " +subtract);
		
		}
		

	}


