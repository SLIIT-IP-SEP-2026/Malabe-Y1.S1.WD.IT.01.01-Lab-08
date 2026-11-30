import java.util.Scanner;

public class IT26102447Lab8Q3 {
	
	public static void main(String[] args) {
		
		int numberArray[] = new int[6];
		int numberCount = 0;
		int userInput;
		
		//Creat a Scanner object for input
		Scanner input = new Scanner(System.in);
		
		//Capture 10 positive numbers into the array
		while(numberCount < 6) {
			
			System.out.print("Enter a positive number (" + (numberCount +1) + "/6): ");
				userInput = input.nextInt();
				
				if (userInput > 0) {
					numberArray[numberCount] = userInput; // Store the positive number
					numberCount++;
				}
				else{
					System.out.println("Error: Please Enter ONLY Positive Numbers"); // Display error					
				}
		}
		
		// Find the maximum number in the array
		int maxNumber = numberArray[0];
		
		for(int count = 0; count < numberArray.length; count++) {
			if (numberArray[count] > maxNumber){
				maxNumber = numberArray[count];
		}
		
	}
	//Print number array
	System.out.println("\nArray contents: ");
	for (int count = 0; count < numberArray.length; count++){
		System.out.print(numberArray[count] + " ");
	}
	System.out.println();
	
	//Display the maximum number
	System.out.println("The Maximum Number Entered: " +maxNumber);
}
}