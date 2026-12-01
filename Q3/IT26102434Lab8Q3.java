import java.util.Scanner;

public class IT26102434Lab8Q3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] myArray = new int[6];
        int number;
        int max = 0;

        
        for(int i = 0; i < 6; i++) {

            System.out.println("Enter a positive number:");
            number = input.nextInt();

            while(number <= 0) {
                System.out.println("Error: Please enter a positive number");
                number = input.nextInt();
            }

            myArray[i] = number;
        }

        
        for(int i = 0; i < 6; i++) {
            if(myArray[i] > max) {
                max = myArray[i];
            }
        }

        System.out.println("Maximum number: " + max);
    }
}