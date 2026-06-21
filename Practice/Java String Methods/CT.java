class CT
{
	public static void main(String[] args)
	{
		String s1 = "string method tutorial";
		String s2 = "compareto method example";
		String s3 = "string method tutorial";
		
		int v1 = s1.compareTo(s2);
		System.out.println("s1 & s2 comparison: "+v1);
		
		int v2 = s1.compareTo(s3);
		System.out.println("s1 & s3 comparison: "+v2);
		
		int v3 = s3.compareTo("compareto method example");
		System.out.println("s2 & string argument comparison: "+v3);  
	}
}