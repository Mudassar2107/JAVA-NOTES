//IndexOfExample(count of a character)
public class Example2
{
	public static void main(String[] args)
	{
		String s1 = "Welcome to Javatpoint";
		int count = 0;
		int startfrom = 0;
		
		for(;;)
		{
			int index = s1.indexOf('o',startfrom);
			
			if(index >= 0)
			{
				//match found.Hence, increment the count
				count = count + 1;
				
				//start looking after the searched index
				startfrom = index + 1;
			}
			
		else
		{
			//the value of index is -1 here.Therefore, terminate the loop
			break;
		}
		}
		
		System.out.println("In the string: " + s1);
		System.out.println("The 'o' character has come " + count + " times");
	}
}