//Case 2: Methods not returning a value
public class Example2
{
	void Voidsum(int a, int b)
	{
		int sum = 0;
		sum = (a+b)/20;
		System.out.println(sum);
	}
	public static void main(String[] args)
	{
		//Example2 e2 = new Example2();
		//e2.Voidsum(40,60);
		new Example2().Voidsum(50,70);
		
		System.out.print("No return keyword is used and program executed successfully");
	}
}	