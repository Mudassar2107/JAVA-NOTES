//Program to print the elements of an array in reverse order.
public class Test19
{
	public static void main(String[] args)
	{
		int a[] = new int[] {5,9,3,6,7};
		System.out.println("Original array: ");
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+" ");
		}
		System.out.println();
		System.out.println("Array in reverse order: ");
		// loop through the array in reverse order
		for(int i=a.length-1;i>=0;i--)
		{
			System.out.print(a[i]+" ");
		}
	}
}