//Java Wrapper in Switch Statement
public class Example8
{
	public static void main(String[] args)
	{
		Integer age = 22;
		switch(age)
		{
			case(15):
			System.out.println("You are under 18");
			break;
			case(21):
			System.out.println("You are eligible to vote");
			break;
			case(55):
			System.out.println("You are senoir citizen");
			break;
			default:
			System.out.println("Invalid age");
			break;
		}
	}
}