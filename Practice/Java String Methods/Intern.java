class Intern
{
	public static void main(String[] args)
	{
		String s1 = "beginnersbook";
		
		// the string intern() metod searches the string "beginnersbook"
		// in the memory pool and returns the reference of it.
		String s2 = "beginnersbook".intern();
		// print true
		System.out.println("s1==s2: "+(s1==s2));
	}
}