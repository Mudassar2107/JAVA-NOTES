//Applications of substring() Method
//1) The substring() method can be used to do some prefix or suffix extraction.
public class Example3
{
	public static void main(String[] args)
	{
		String str[]=
		{
			"Mudassar Sayeed",
			"Fahmida Sayeed",
			"Noman Sayeed",
			"Hena Sayeed",
			"Rehan Reza",
			"Zayan Reza",
		};
		
		String surName = "Sayeed";
		int surNamesize = surName.length();
		
		int size = str.length;
		
		for(int j=0; j<size; j++)
		{
			int length = str[j].length();
			//extracting the surname
			String substr = str[j].substring(length-surNamesize);
			
			// checks whether the surname is equal to "Sayeed" or not
			if(substr.equals(surName))
			{
				System.out.println(str[j]);
			}
		}
	}
}