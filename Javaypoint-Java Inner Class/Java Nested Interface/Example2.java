//Example of nested interface which is declared within the class
class A
{
	interface Notice
	{
		void printNotice();
	}
}

class Example2 implements A.Notice
{
	public void printNotice()
	{System.out.println("Today's all classes are cancel due to bad weather.");}
	
	public static void main(String[] args)
	{
		A.Notice obj = new Example2();
		obj.printNotice();
	}
}