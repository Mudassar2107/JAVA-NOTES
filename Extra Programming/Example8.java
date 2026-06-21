//count the n element in an array
public class Example8
{
	public static void main(String[] args)
	{
		int[] arr = {10,5,40,20,2,4,20,50,60,89};
		int count = countElementsOfSum100(arr);
		System.out.println(count);
	}
	static int countElementsOfSum100(int arr[])
	{
		int sumArr = 0;
		int count=1;
		for(int i=0; i<arr.length; i++)
		{
			sumArr  = sumArr + arr[i];
			if(sumArr>=100)
			{
			   //count++;
			   break;
			}
			count++;
		}
		return count;
	}
}