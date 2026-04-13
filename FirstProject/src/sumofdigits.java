import java.util.Scanner; // import Scanner to take input

public class sumofdigits {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in); 

        int n; 
        int sum = 0; 

        System.out.print("How many numbers do you want to enter? ");
        n = input.nextInt(); 

        
        for(int i = 0; i < n; i++) {

            System.out.print("Enter number: ");
            int num = input.nextInt();

            sum = sum + num; 
        }

        System.out.println("Total sum is: " + sum); 

        input.close(); 
    }
}