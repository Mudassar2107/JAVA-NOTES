//String and StringBuffer HashCode Test
public class Test2
{
	public static void main(String[] args)
	{
		System.out.println("hashCode test of string:");
		String s = "java";
		System.out.println(s.hashCode());
		s = s + "tpoint";
		System.out.println(s.hashCode());
		
		System.out.println("hashCode test of stringbuffer:");
		StringBuffer sb = new StringBuffer("java");
		System.out.println(sb.hashCode());
		sb.append("tpoint");
		System.out.println(sb.hashCode());
	}
}