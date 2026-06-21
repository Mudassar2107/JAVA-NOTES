// java program to illustrate creating an array
// of integer, puts some values in the array.
// and print each value to standard o/p.

class A3
{
	public static void main(String[] args)
	{
		// declares an array of integers.
		int a[];
		
		// allocating memory for 6 integers.
		a = new int[6];
		
		// initialize the elements of the array
		a[0] = 20;
		a[1] = 30;
		a[2] = 40;
		a[3] = 50;
		a[4] = 60;
		a[5] = 70;
		
		// accessing the elements of the specified array
		for(int i = 0; i < 6; i++)
		System.out.println("Element at index " + i +" : "+ a[i]);
	}
}