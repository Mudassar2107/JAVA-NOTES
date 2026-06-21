//WAP to find the larger of three numbers
public class Example18
{
	public static void main(String[] args)
	{
		int x=87,y=90,z=20;
		if(x>y && x>z)
		{
			System.out.println("x is greater number "+x);
		}
		else if(y>x && y>z)
		{
			System.out.println("y is greater number "+y);
		}
		else
		{
			System.out.println("z is greater number "+z);
		}
	}
}