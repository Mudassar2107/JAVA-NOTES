public class Example2
{
	int roll_no;
	String name;
	
	public static void main(String[] agrs)
	{
		Example2 e1 = new Example2();
		e1.roll_no = 1;
		e1.name = "Shadab";
		System.out.println("Name is "+e1.name+" and roll number is "+e1.roll_no);
		
		Example2 e2 = new Example2();
		e2.roll_no = 2;
		e2.name = "Yusuf";
		System.out.println("Name is "+e2.name+" and roll number is "+e2.roll_no);
	}
}