public class Addition
{
	public static void main(String[] args)
	{
		int a = 80;
		int b = 200;
		// method calling 
		int c = add(a,b); // a n b are actual parameters
		System.out.println("The sum of a and b is=" + c);
	}
	// user defined method 
	public static int add(int x1,int x2) // x1 and x2 are formal parameters
	{
		int s;
		s = x1+x2;
		return s; // returning the sum
	}
}