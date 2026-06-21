//Methods with void return type
public class Example3
{
	void demoFn(int k)
	{
		if(k < 10)
			return;
		++k;
	}
	public static void main(String[] args)
	{
		new Example3().demoFn(6);
		
		System.out.println("Load successfully..");
	}
}