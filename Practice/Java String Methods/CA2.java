class CA2
{
	public static void main(String[] args)
	{
		String s = "beginnerbook";
		
		// initialized the counter to 0
		int counter = 0;
		
		for (int i=0; i<=s.length()-1; i++)
		{
			if(s.charAt(i) == 'b')
			{
				// increasing the counter value at each occurrence of 'b'
				counter++;
			}
		}
		System.out.println("Char 'b' occurred "+counter+" times in the string"); 
	}
}