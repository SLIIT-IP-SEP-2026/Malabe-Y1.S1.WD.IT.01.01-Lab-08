import java.util.Scanner;

public class IT26102630Lab8Q1B {
	
    public static void main(String[] args) {
		
		// Declare "myArray" and "evenArray" of size 5 for integers
		int[] myArray = new int[5];
		int[] evenArray = new int[5];
		
		int evenCount = 0; // Counter for even numbers
		
		// Create a Scanner object for input
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter 5 numbers");
		
		// Capture 5 numbers from user
		for (int count = 0; count < myArray.length; count++) {
			System.out.print("Enter Number " + (count + 1) + ": ");
			myArray[count] = input.nextInt(); // Read integer input
		}
		
		// Find even numbers in "myArray" and copy them to "evenArray"
		for (int count = 0; count < myArray.length; count++) {
			if (myArray[count] % 2 == 0) {
				evenArray[evenCount] = myArray[count];
				evenCount++;
			}
		}
		
		// Print the "myArray"
		System.out.println("\nmyArray Contents: ");
		for (int count = 0; count < myArray.length; count++) {
			System.out.print(myArray[count] + " ");
		}
		
		System.out.println();
		
		// Print the "evenArray"
		System.out.println("\nmyArray Contents: ");
		for (int count = 0; count < evenArray.length; count++) {
			System.out.print(evenArray[count] + " ");
		}
	}
}
				
			
			