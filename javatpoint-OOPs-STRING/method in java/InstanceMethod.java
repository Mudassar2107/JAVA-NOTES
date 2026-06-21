public class InstanceMethod
{
	public static void main(String[] args)
	{
		// creating an obj of the class
		InstanceMethod im = new InstanceMethod();
		// invoking instance method
		System.out.println("The sum is:"+im.add(58,93));
	}
	int s;
	// user-defined method because we have not use static keyword
	public int add(int a,int b)
	{
		s = a+b;
		// returning the sum
		return s;
	}
}