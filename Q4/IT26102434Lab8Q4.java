import java.util.Scanner;

public class IT26102434Lab8Q4 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] studentsArray = new int[8];
        int id;
        int searchID;
        boolean found = false;

        // Input Student IDs
        for(int i = 0; i < 8; i++) {

            System.out.println("Enter Student ID:");
            id = input.nextInt();

            while(id <= 0) {
                System.out.println("Error: Please enter a valid Student ID");
                id = input.nextInt();
            }

            studentsArray[i] = id;
        }

        // Search for Student ID
        System.out.println("Enter Student ID to search:");
        searchID = input.nextInt();

        for(int i = 0; i < 8; i++) {
            if(studentsArray[i] == searchID) {
                found = true;
                break;
            }
        }

        // Display result
        if(found) {
            System.out.println("Student is Available");
        } else {
            System.out.println("Student is Not Available");
        }
    }
}