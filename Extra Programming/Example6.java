//finding the average of given number in array
public class Example6
{
	public static void main(String[] args)
	{
		int[] arr = {100,20,65,30,16};
		sumOfNum(arr);
		//System.out.println(sum);
	}
	static void sumOfNum(int arr[])
	{
		int sumArr = 0;
		//float average = 0;
		for(int i=0; i<=arr.length-1; i++)
		{
			sumArr = sumArr+arr[i];
		}
		//return sumArr;
		//return average;
		double average = sumArr/arr.length;
		System.out.println(average);
	}
}
//for(int i=0; i<=arr.length-1; i++)
//for(int i=0; i<arr.length; i++)