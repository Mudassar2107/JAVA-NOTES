////Applications of substring() Method
//The substring() method can also be used to check whether a string is a palindrome or not.
public class Example4
{
	public boolean isPalindrome(String str)
	{
		int size = str.length();
		
		//handling the base case
		if(size == 0 || size == 1)
		{
			//an empty string
			//or a string of only one character
			//is always a palindrome
			return true;
		}
		
		String f = str.substring(0,1);
		String l = str.substring(size - 1);
		if(l.equals(f))
		{
			//recursively finding teh solution using the substring() method
			//reducing the number of character of the by 2 for the next recursion
			return isPalindrome(str.substring(1, size - 1));
		}
		return false;
	}
		
		//main method
		public static void main(String[] args)
		{
			Example4 obj = new Example4();
			String str[] = 
			{
				"madam",
				"eye",
				"rock",
				"noon",
				"mill",
			};
			int size = str.length;
			for(int j=0; j<size; j++)
			{
				if(obj.isPalindrome(str[j]))
				{
					System.out.println(str[j] + " is a palindrome.");
				}
				else
				{
					System.out.println(str[j] + " is not a palindrome.");
				}
			}
	    }
}