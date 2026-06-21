//printing the even number in an array
public class Example9
{
	public static void main(String[] args)
	{
		int[] arr = {5,2,7,9,20,6,43,89,78};
		evenNum(arr);
		//System.out.println(even);
	}
	static void evenNum(int arr[])
	{
		//int evenNo;
		for(int i=0; i<arr.length; i++)
		{
			if(arr[i]%2==0)
			{
				System.out.println(arr[i]);
			}
		}
	}
}