//Example of nextToken(String delim) method of StringTokenizer class
import java.util.*;

public class Test2
{
	public static void main(String[] args)
	{
		StringTokenizer st = new StringTokenizer("my,name,is,mudassar");
		
		//printing next token
		System.out.println("Next token is : " + st.nextToken(","));
	}
}