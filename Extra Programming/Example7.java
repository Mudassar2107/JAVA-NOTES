//finding the element in an array
public class Example7
{
	public static void main(String[] args)
	{
		int[] arr = {100,20,65,30,16};
		boolean contains = hasArrayContainNumber(arr, 100);
		System.out.println(contains);
	}
	static boolean hasArrayContainNumber(int arr[], int number)
	{
		boolean contains = false;
		for(int i=0; i<arr.length; i++)
		{
			if(number == arr[i])
			{
				contains=true;
				break;
			}
		}
	return contains;
	}
}
//for(int i=0; i<=arr.length-1; i++)
//for(int i=0; i<arr.length; i++)