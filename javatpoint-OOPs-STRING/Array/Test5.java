// java program to return an array from the method
class Test5
{
	// creating method which returns an array
	static int[] get()
	{
		return new int[] {10,90,50,80,60};
	}
	
	public static void main(String[] args)
	{
		// calling method which returns an array
		int a[] = get();
		
		// printing the values of an array
		for(int i=0;i<a.length;i++)
			System.out.println(a[i]);
	}
}
