// java program to demonstrate
// passing of array to method

class A6
{
	public static void main(String[] args)
	{
		// initialize array
		int b[] = new int [] {1,3,5,7,8,10};
		int sum = 0;
		
		// loop through the array to calculate sum of elements
		for(int i = 0; i < 6; i++)
		{ sum = sum + b[i]; }
		System.out.println("Sum of all the elements of ab array: "+ sum);
	}
}