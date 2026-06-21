// java prgram to illustrate how to declare, instantiate, initialize
// and traverse the java array.

class Test
{
	public static void main(String []args)
	{
		int a[] = new int[7]; // declaration and instantiation
		a[0] = 21;
		a[1] = 98;
		a[2] = 45;
		a[3] = 62;
		a[4] = 43;
		a[5] = 35;
		a[6] = 96;
		
		// traversing array
		for (int i=0;i<a.length;i++) // length is the property of array
		System.out.println(a[i]);
	}
}