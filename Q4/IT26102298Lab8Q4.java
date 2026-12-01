import java.util.Scanner;
public class IT26102298Lab8Q4 {
	public static void main(String[] args) {
		Scanner input = new Scanner((System.in);
		int[] studentsArray = new int[8];
		int count = 0;
		
		while (count <8) {
			System.out.print("Enter Student ID for Student"+(count + 1) + " : " );
			int id = scanner.nextInt();
			
			if(id <= 0 ) {
				System.out.println("Error: please Enter ONLY Positive Numbers");
		}else{
			studentsArray[count] = id;
			count++;
			
		}
		}
		
	System.out.print("\nEnter a Student ID  to Search:");
	int searchID = scanner.nextint();
	boolean found = false;
	
	for (int i=0; i<studentsArray.length; i++){
		if (studentsArray[i] == searchId) { 
		found = true;
		break;
		}
	}
	if(found){
		System.out.println("Student is Available");
	}else{
    System.out.println("Student is Not Available");
	}
	scanner.out.print();
	