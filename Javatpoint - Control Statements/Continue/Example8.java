//Case 3: Continue statement inside do while loop
//import java.util.*;
public class Example8
{
	public static void main(String[] args)
	{
		int i = 0;
		
		do
		{
			if(i==8 || i==14)
			{
				i += 2;
				continue;
			}
			System.out.print(i+" ");
			i += 2;
		}
		while(i<=34);
	}
}