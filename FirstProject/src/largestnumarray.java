
public class largestnumarray {

	public static void main(String[] args) {
		int[] numbers = {20,30,11,60,23,49,32,5};
		for(int i=0;i<numbers.length;i++) {
		 for(int j=i+1;j<numbers.length;j++) {
			 if(numbers[i]<numbers[j]) {
				 int temp=numbers[i];
				 numbers[i] = numbers[j];
				 numbers[j] = temp;
			 }
		 }
		 
			
		}
		for(int k=0;k<numbers.length;k++) {
			 System.out.println(numbers[k]);
		 }

	}

}
