class SS1
{
	public static void main(String[] args)
	{
		String mystring = "Lets Learn Java";
		/* the index starts with 0, similar to that we see in the arrays
		* te character at index 0 is s and index 1 is u , since the beginIndex
		* is inclusive, the substring is starting with char 'u'
		*/
		System.out.println("substring(1):" +mystring.substring(1));
		
		// when we pass both beginIndex and endIndex, the length of returned
		// substring is always endIndex - beginIndexwhich is 3-1=2 in this example
		// point to note is that unlike beginIndex, the endIndex is exclusive, that is
		// why char ai index 1 is present in substring while thw character at index 3
		// is not present.
		
		System.out.println("substring(1,3): "+mystring.substring(1,3));
	}
}