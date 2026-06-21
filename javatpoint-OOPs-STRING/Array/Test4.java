// java program to demonstrate the way of passing an anonymous array
// to method.
public class Test4
{
	// creating a method which receives an array as a parameter
	static void printArray(int a[])
	{
		for(int i=0;i<a.length;i++)
			System.out.println(a[i]);
	}
	
	public static void main(String[] args)
	{
		printArray(new int[] {10,25,63,98,65}); //passing anonymous array to method
	}
}