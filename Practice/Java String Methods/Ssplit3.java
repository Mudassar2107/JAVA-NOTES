public class Ssplit3
{
	public static void main(String[] args)
	{
		String y = "helloxyzhixyzbye";
		String [] ar = y.split("xyz");
		
		for (String s : ar)
		System.out.println(s);
	}
}