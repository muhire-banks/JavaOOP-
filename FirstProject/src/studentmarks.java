
public class studentmarks {

	public static void main(String[] args) {
	int[] marks= {10,20,98,40,22,77,88,12,44,67};
	int sum=0;
	int avg=0;
	for(int i=0;i<marks.length;i++) {
		 sum= sum+marks[i];
		
	}
	avg=sum/marks.length; 
	System.out.println("the avarage is:" +avg);

	 
		System.out.println("The sumn of marks is:" +sum);
	}

}
