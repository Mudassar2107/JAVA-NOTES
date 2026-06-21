//Case 1: Methods returning a value
public class Example1
{
static int SS(int x, int y)
	{
		int sum = 0;
		sum = (x+y)/10;
		
		return sum;
	}
	public static void main(String[] args)
	{
		System.out.println(Example1.SS(100,150));
	}
}

//System.out.println(new Example1().SS(x,y));