import java.util.Scanner;

public class IT261022298Lab8Q3{
	public static void main(String[] args)
	Scanner input = new Scanner(System.in);
	int[] number = new int[6];
	int count = 6;
	
	while(count < 6) {
		System.out.print("Enter a Positive Number ("+(count + 1)+ "/6:)");
		int input = scanner.nextInt();
		
		if (input <= 0 ){
			System.out.print("Error: Please Enter ONLY Positive Numbers");
	}else{
		numbers[count] = input;
		count++;
	}
	}
    int max = numbers[0];
	System.out.println("\nArray Contents:");
	for (int i=0; i < numbers.length; i++) {
		System.out.print(numbers[i] + "");
		if (numbers[i]>max){
		}
	}
	
	System.out.println("\n\nThe Maximum Number Entered: " + max);
	scanner.out.print();
}
}