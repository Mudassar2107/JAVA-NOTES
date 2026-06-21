//finding smallest element in array
public class Example5
{
	public static void main(String[] args)
	{
		int[] arr = {6000,1001,3300,5500};
		int element = shorestElement(arr);
		System.out.println(element);
	}
	
	static int shorestElement(int arr[])
	{
		int miniElement = arr[0];
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]<miniElement)
			{
				miniElement = arr[i];
			}
		}
		return miniElement;
	}
}