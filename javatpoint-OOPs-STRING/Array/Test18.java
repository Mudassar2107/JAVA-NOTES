//Program to print the elements of an array.
class Test18
{
	public static void main(String[] args)
	{
		// initialize array
		int a[] = new int[] {5,98,65,32,45};
		System.out.println("Elements of given array: ");
		// loop through the array by incrementing value of i
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
	}
}