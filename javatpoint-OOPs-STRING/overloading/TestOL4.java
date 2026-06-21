class TestOL4
{
	void sum(int a,int b){System.out.println("int arg method invoked");}
	void sum(long a,long b){System.out.println("long arg method invoked");}
	
	public static void main(String []args)
	{
		TestOL4 ol = new TestOL4();
		ol.sum(30,50);
		ol.sum(20L,63L);
	}
}