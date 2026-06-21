public class C1
{
	public static void main(String[] args)
	{
		try
		{
		int a[] = {2,7,9,5,3};
		// my array has only 5 elements but we are trying to
		// display the value of 8th element. it should throw
		// ArrayIndexOutOfBoundsException
		System.out.println(a[7]);
		}
		catch(ArrayIndexOutOfBoundsException x)
		{
			System.out.println("the specified index does not exist " +
			"in array. Plz correct the error.");
		}
		System.out.println("Keep Work Hard");
	}
}