class Contain
{
	public static void main(String[] args)
	{
		String s = "Do you Like eatching 13 Reasons Why";
		System.out.println(s.contains("likes"));
		
		// this will print false as the contains() method is
		// case sensitive. Here we have mentioned letter "l"
		// in upper case nd in the actual string we haeve this
		// letter in the lower case.
		
		System.out.println(s.contains("Like"));
		System.out.println(s.contains("Reasons"));
		System.out.println(s.contains("Why"));
	}
}