//Sum of integers numbers using array
public class Example2
{
	public static void main(String[] args)
	{
		int[] arr = {8,7,9,5};
		int sum = sumOfNum(arr);
		System.out.println(sum);
	}
	static int sumOfNum(int arr[])
	{
		int sumArr = 0;
		for(int i=0; i<=arr.length-1; i++)
		{
			sumArr = sumArr+arr[i];
		}
		return sumArr;
	}
}