// java program to demonstrate
// return of array from method

class A7
{
	public static void main(String[] args)
	{
		int b[] = m1();
		for (int i = 0; i < 4; i++)
		System.out.println(b[i]+" ");
	}
	
	public static int[] m1()
	{
		// returning array
		return new int[] {4,8,9};
	}
}