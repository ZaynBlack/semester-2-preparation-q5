public class q4
{
	public static void main (String[] args)
	{
		
		int p , q ;
		
		int r = 1 ;
		
		while(r<=5){
			
			int i = 1 ;
			
			while(i<=5){
			System.out.print(" *");
			i++;
			}
			
			System.out.println(" ");
						
			r++ ;
			
		}
		
		System.out.println("  ");
		
		for (p=1; p<=5; p++){
			for (q=1; q<=p; q++){
				
				System.out.print(" *");
				
			}
			System.out.println(" ");
		}
		
	}
}

