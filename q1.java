
public class q1
{
public static void main (String[] args)
	{
		
		int miles , yards ;
		double kilometer ;
		
		miles = 26 ;
		yards = 385 ;
		
		kilometer = (miles + (yards / 1760))*1.609 ;
		
		System.out.println("There are " + kilometer + " kilometers");
		
	}
}