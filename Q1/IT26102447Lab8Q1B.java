import java.util.Scanner;

public class IT26102447Lab8Q1B {
    public static void main(String[] args) {
        int[] myArray = new int[5];
        int[] evenArray = new int[5];
        int evenCount = 0; // Counter for even number

        // Create scanner object for input
        Scanner input = new Scanner(System.in);

        System.out.println("Enter 5 Numbers: ");

        // Capture 5 numbers
        for (int i = 0; i < myArray.length; i++) {
            System.out.print("Enter Number" + (i+1) + ": ");
            myArray[i] = input.nextInt();
        }

        // Find even numbers
        for (int i = 0; i < myArray.length; i++) {
            if (myArray[i] % 2 == 0) {
                evenArray[evenCount] = myArray[i];
                evenCount++;
            }
        }

        System.out.println("Even array contents: ");
        for (int i = 0; i < evenCount; i++) {
            System.out.print(evenArray[i] + " ");
        }
    }
}