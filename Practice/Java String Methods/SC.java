class SC
{
	public static void main(String[] args)
	{
		// one way od foing concantenation
		String s1 = "welcome";
 		s1 = s1.concat(" to ");
		s1 = s1.concat(" string handling ");
		System.out.println(s1);
		
		// other way of doing concantenation in one line
		String s2 = "this";
		s2 = s2.concat(" is").concat(" just a").concat(" string");
		System.out.println(s2);
	}
}