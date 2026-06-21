//finding largest element in array
public class Example4
{
	public static void main(String[] args)
	{
		int[] arr = {1000,2001,3300,400};
		int element = largestElement(arr);
		System.out.println(element);
	}
	
	static int largestElement(int arr[])
	{
		int maxElement = arr[0];
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]>maxElement)
			{
				maxElement = arr[i];
			}
		}
		return maxElement;
	}
}