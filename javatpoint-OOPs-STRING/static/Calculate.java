class Calculate
{
	static int cube(int c)
	{
		return c*c*c;
	}
	public static void main(String[] args)
	{
		int result = Calculate.cube(9);
		// Calculate.cube(5);
		System.out.println(result);
	}
}