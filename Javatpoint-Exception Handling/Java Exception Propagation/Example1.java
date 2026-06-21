//By default Unchecked Exceptions are forwarded in calling chain (propagated).
public class Example1
{
		void m()
		{
			int data = 65/0;		
		}
		void n()
		{
			m();
		}
		void p()
		{
			try
			{
				n();
			}
			catch(Exception e)
			{
				System.out.println("Exception Handled");
			}
		}
		public static void main(String[] args)
		{
			Example1 obj = new Example1();
			obj.p();
			System.out.println("Exception Propagation Example");
		}		
}