import java.util.Locale;
class Upper
{
	public static void main(String[] args)
	{
		String s = "this is a test jvm";
		// standard method of conversion
		System.out.println(s.toUpperCase());
		
		// by specifying locale
		System.out.println(s.toUpperCase(Locale.CHINA));
	}
}