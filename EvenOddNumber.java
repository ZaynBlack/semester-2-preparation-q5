import java.util.Scanner ;

public class EvenOddNumber
{
	public static String findEvenOrOdd(int i){
		
		if (i%2==0){
			return " Even " ;
		}else {
			return " odd " ;
		}
		
	}
	
	public static void main (String[] args)
	{
		
		Scanner sc = new Scanner (System.in) ;
		
		System.out.print("Enter a number : ");
		int number = sc.nextInt();
		
		String num = findEvenOrOdd (number);
		
		System.out.println("");
		
		System.out.println("The number is a " + num + " number");
		
	}
	
}

