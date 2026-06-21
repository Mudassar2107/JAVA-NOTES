public class IE1
{
	public static void main(String[] args)
	{
		String s = "Java String";
		char c1 = 'J';
		char c2 = 'S';
		String ss = "tri";
		int posOfJ = s.indexOf(c1);
		int posOfS = s.indexOf(c2);
		int posOfSS = s.indexOf(ss);
		System.out.println(posOfJ);
		System.out.println(posOfS);
		System.out.println(posOfSS);
	}
}