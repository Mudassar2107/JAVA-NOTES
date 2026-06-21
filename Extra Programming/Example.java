public class Example
{
	public static void main(String[] args)
	{
		int sum = sumOfNumbers(10);
		System.out.println(sum);
		
		//int sum = sumOfOddNumbers(10);
		//System.out.println(sum);
	}
	
	static int sumOfNumbers(int number) 
	{
		int sum=0;
		for(int i=1; i<=number; i++)
		{
			sum=sum+i;
		}			
		return sum;
	}
	static int sumOfOddNumbers(int n) 
	{
		int sumOdd=0;
		for(int i=1; i<=n; i=i+2)
		{
			sumOdd=sumOdd+i;
		}			
		return sumOdd;
	}
}

//if(i%2 !=0)
//{sumOdd=sumOdd+i;}