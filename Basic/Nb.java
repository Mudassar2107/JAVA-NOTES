//Finding largest of three numbers using if-else..if.
public class Nb
{
	public static void main(String[] args)
	{
		int x=18,y=26,z=12;
		
		if(x>=y && x>=z)
			System.out.println(x+" is the largest number");
		
		else if(y>=x && y>=z)
			System.out.println(y+" is the largest number");
		
		else 
			System.out.println(z+" is the largest number");
	}
}