// Example of Instance variable
public class Ins
{
	String I = "It is not an attitude. It is the way I am.";
	public static void main(String[] args)
	{
		Ins i1 = new Ins();
		Ins i2 = new Ins();
		Ins i3 = new Ins();
		
		System.out.println(i1.I);
		System.out.println(i2.I);
		System.out.println(i3.I);
		
		i2.I = "The harder I work, the luckier I get.";
		
		System.out.println(i1.I);
		System.out.println(i2.I);
		System.out.println(i3.I);
	}
}