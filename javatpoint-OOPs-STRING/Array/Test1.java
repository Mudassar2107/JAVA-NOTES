// java prgram to illustrate how to declaration, instantiation
// and initialization of java array in a single line.

class Test1
{
	public static void main(String []args)
	{
		int a[] = {7,98,65,32}; // declaration and instantiation
		
		// printing array
		for (int i=0;i<a.length;i++) // length is the property of array
		System.out.println(a[i]);
	}
}