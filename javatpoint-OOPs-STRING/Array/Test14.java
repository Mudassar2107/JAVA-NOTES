// Program to copy all elements of one array into another array.
public class Test14
{
	public static void main(String[] args)
	{
		int a1[] = new int[] {1,5,9,6,5};
		// create another array a2 with size of a1
		int a2[] = new int[a1.length];
		// copying all elements of one array into another
		for(int i=0;i<a1.length;i++)
		{
			a2[i]=a1[i];
		}
		
		// displaying elements of array a1
		System.out.println("Element of original array: ");
		for(int i=0;i<a1.length;i++)
		{
			System.out.print(a1[i]+" ");
		}
		System.out.println();
		
		//displaying elements of array a2
		System.out.println("Element of new array: ");
		for(int i=0;i<a2.length;i++)
		{
			System.out.print(a1[i]+" ");
		}
	}
}