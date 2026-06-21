public class Example1
{
	int length;
	int breadth;
	
	Example1(int l, int b)
	{
		length = l;
		breadth = b;
	}
	public int setDim()
	{
		int results = length*breadth;
		return results;
	}
	public void getArea()
	{
		System.out.println("Area = "+setDim());
	}
	
	public static void main(String[] args)
	{
		Example1 ex = new Example1(9,5);
		ex.getArea();
		
		Example1 ex1 = new Example1(10,9);
		ex1.getArea();
	}
}