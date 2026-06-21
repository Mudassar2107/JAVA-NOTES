public class Example5
{
	//static int CompareNum(int x, int y)
	int CompareNum(int x, int y)
	{
		System.out.println("x = "+x+"\ny = "+y);
			
		if(x>y)
			return x;
		else
			return y;
	}
	public static void main(String[] args)
	{
		Example5 e5 = new Example5();
		int result = e5.CompareNum(65,45);
		System.out.println(result);
	}
}