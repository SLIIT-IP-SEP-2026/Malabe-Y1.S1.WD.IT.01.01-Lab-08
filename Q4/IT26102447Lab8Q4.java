import java.util.Scanner;

public class  IT26102447Lab8Q4 {
	
	public static void main(String[] args) {
		int userInput;
		int searchID;
		
		boolean status = true;
		boolean found = false;
		
		//Declare the array with size of 8
		int[] studentsArray = new int[8];
		
		//Create a scanner object for input
		Scanner input = new Scanner(System.in);
		
		// Input student IDs into the array
		for ( int count = 1; count < studentsArray.length; count++) {
			
			while (status) {
				System.out.print("Enter student ID for student" +" "+(count) + " :" );
				userInput = input.nextInt();
				
				if (userInput > 0) {
					studentsArray[count] = userInput; // Store the positive student ID
					break; // Exit inner while loop only, on valid input
				}
				else {
					System.out.println("Error: Please Enter ONLY Positive Numbers"); // Display Error
				}
			}
		}
		System.out.println();
		
		//Ask user to enter student ID to search
		System.out.print("Enter a student ID to search: ");
		searchID = input.nextInt();
		
		//Search for the student ID in the array
		for(int count = 0; count < studentsArray.length; count++) {
			
			if(studentsArray[count] == searchID) {
				found = true;
				break; // Exit the for loop, if found
			}
		}
		System.out.println();
		
		//Display the result
		
		if(found){
			System.out.println("Student is Available");
		}
		else {
			System.out.println("Student is NOT Available");
		}
		
		
	}
}