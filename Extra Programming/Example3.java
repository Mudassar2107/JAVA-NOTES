//Sum of positive integers numbers using array
public class Example3
{
	public static void main(String[] args)
	{
		int[] arr = {9,5,10,-6,2,-9,11};
		int sum = sumOfNum(arr);
		System.out.println(sum);
	}
	static int sumOfNum(int arr[])
	{
		int sumArr = 0;
		for(int i=0; i<=arr.length-1; i++)
		{
			if(arr[i]>=0)
			{
				sumArr=sumArr+arr[i];
			}
		}
		return sumArr;
	}
}