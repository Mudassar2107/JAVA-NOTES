//Pitfalls of Loops
public class Example1
{
	public static void main(String[] args)
	{
		for(int i=5; i!=0; i-=2)
		{
			System.out.println(i);
		}
		int z = 6;
		while(z == 6)
		{
			System.out.println("In the while loop");
		}
	}
}