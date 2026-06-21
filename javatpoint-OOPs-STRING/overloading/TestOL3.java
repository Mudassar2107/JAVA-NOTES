class TestOL3
{
	void sum(int a,long b){System.out.println(a+b);}
	void sum(int a,int b,int c){System.out.println(a+b+c);}
	public static void main(String[] args)
	{
		TestOL3 ol = new TestOL3();
		ol.sum(20,63);
		ol.sum(30,25,52);
	}
}