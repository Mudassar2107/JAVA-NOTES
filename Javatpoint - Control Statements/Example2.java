public class Example2
{
	public static void main(String[] args)
	{
		int marks[] = {89,78,98,85,105};
		int highest_marks = maximum(marks);
		System.out.println(highest_marks);
	}
	
	static int maximum(int[] number)
	{
		int highest = number[0];
		for(int num : number)
		{
			if(num>highest)
			{
				highest = num;
			}
		}
		return highest;
	}
}