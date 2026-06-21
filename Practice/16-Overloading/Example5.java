//Can we overload java main() method?
//Yes.
public class Example5
{
	public static void main(String[] args)
	{
		System.out.println("main with string[]");
	}
	public static void main(String args)
	{
		System.out.println("main with string");
	}
	public static void main()
	{
		System.out.println("main without args");
	}
}