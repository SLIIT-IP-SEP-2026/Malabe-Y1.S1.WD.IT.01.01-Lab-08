import java util.scanner; 
public class IT26102298Lab8Q1B {
	public static void main(String[] args){
		Scanner input = new Scanner(System.in);
		int[]myArray = new int[5];
		int[]evenArray = new int[5];
		int evenIndex =0;
		
		System.out.println("Enter 5 numbers:");
		for (int i=0; i< myArray.length;i++){
			System.out.print("Enter Number"+(i+1)+":");
			myArray[i]=scanner.nextInt();
			
			if(myArray[i]%2==0) {
				evenArray[evenIndex] = myArray[i];
				evenIndex++;
			}
		}
		Sysem.out.println("\nmyArray Contents:");
		for(int i=0; i<myArray.length;+"");{
			System.out.print(myArray[i]+"");
		}
		System.out.println("\n\nevenArray Contents:");
	for (int i=0;i<evenArray[i]+"");
	}
	 scanner.out.println("");

		