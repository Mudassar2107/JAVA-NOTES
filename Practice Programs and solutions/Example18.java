//Add two numbers (version 3) (command line input)
public class Example18
{
	public static void main(String[] args)
	{
		if(args.length==2)
		{
			int i = Integer.parseInt(args[0]);
			int j = Integer.parseInt(args[1]);
			int sum = i+j;
			System.out.println(" Sum of "+i+" and "+j+" is: "+sum);
		}
		else
			System.out.println("No argument is given");
	}
}