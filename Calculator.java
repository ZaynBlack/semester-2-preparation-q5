public class Calculator 
{
	public static int add (int i , int p) {
		return i + p ;
	}
	
	public static int multiply(int i , int p){
		return i * p ;
	}
	
	public static int square(int i){
		return i * i ;
	}
	
	public static void main (String[] args)
	{
		
		int x = square(add(multiply(3,4),multiply(5,7)));
		
		int y = add(square(add(4,7)),square(add(8,3)));
		
		System.out.println("Answer of q1 is " + x);
		System.out.println("Answer of q2 is " + y);
		
	}
	
}