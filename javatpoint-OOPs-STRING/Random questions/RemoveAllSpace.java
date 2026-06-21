//remove all white spaces from a string in java
public class RemoveAllSpace
{
	public static void main(String[] args)
	{
		String s = "My  name  Is  Mudassar";
		
		// 1st way
		String noSpaceStr1 = s.replaceAll("\\s",""); // using built in method
		System.out.println(noSpaceStr1);
		
		/*2nd way
		char[] strArray = s.toCharArray();
		StringBuffer sb = new StringBuffer();
		for(int i=0;i<strArray.length;i++)
		{
			if((strArray[i] != '') && (strArray[i] != '\t'))
			{
				sb.append(strArray[i]);
			}
		}
		String noSpaceStr2 = sb.toString();
		System.out.println(noSpaceStr2); */
	}
}