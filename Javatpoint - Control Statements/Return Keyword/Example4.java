public class Example4
{
	int CompareNum()
	{
		int x = 17;
		int y = 50;
		
		System.out.println("x: " + x + "\ny: "+y);
		
		if(x>y)
			return x;
		else
			return y;
	}
	public static void main(String[] args)
	{
		//System.out.println(new Example4().CompareNum());
		Example4 e4 = new Example4();
		int result = e4.CompareNum();
		System.out.println(result);
	}
}