public class Slength1
{
	public static void main(String[] args)
	{
		String s = "Hi guys    its me Mudassar";
		
		// length of the string
		System.out.println("length of the string: "+s.length());
		
		// length of the string without spaces
		System.out.println("length of string without spaces: "+ 
		s.replace(" ", "").length());
	}
}