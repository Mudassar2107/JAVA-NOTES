//Java Member Inner Class Example
class Example1
{
	int data = 52;
	
	class Inner
	{
		void mg()
		{
			System.out.println("data is : "+data);
		}
	}
	public static void main(String[] args)
	{
	Example1 obj = new Example1();
	Example1.Inner in = obj.new Inner();
	in.mg();
	}
}