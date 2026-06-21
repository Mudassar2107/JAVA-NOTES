//Simple example of StringTokenizer class
import java.util.StringTokenizer;
public class Test1
{
	public static void main(String[] args)
	{
		StringTokenizer st = new StringTokenizer("my name is mudassar"," ");
		while(st.hasMoreTokens())
		{
			System.out.println(st.nextToken());
		}
	}
}