// Example of Local variable
public class Lcl
{
	public String l = "I will be BETTER tomorrow...!";
	
	public void mi()
	{
		// local variable
		String l = "Alhamduillah";
		System.out.println(l);
	}
	
	public static void main(String[] args)
	{
		// creatinh object
		Lcl c = new Lcl();
		
		// we are calling the method, that changes the
		// value of l. we are displaying l again local
		// the method call, to demonstrate that the local
		// variable scope is limited to the method itself
		
		System.out.println("Calling Method");
		c.mi();
		System.out.println(c.l);
	}
}