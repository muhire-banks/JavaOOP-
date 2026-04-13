
public class commonelement {

	public static void main(String[] args) {
		 
		int[] arr1 = {10,13,15,18,49};
		
		int[] arr2 = {15,20,30,49,11};
		
		for(int i=0;i<arr1.length;i++) {
			for(int j=0; j<arr2.length;j++) {
				 
				if (arr1[i]==arr2[j]) {
					System.out.println(arr1[i]);
				}
			}
		}

	}

}
