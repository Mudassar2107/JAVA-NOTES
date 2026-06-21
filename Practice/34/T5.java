import java.io.*;
class X
{
	void m() throws IOException
	{
		throw new IOException("Device error");
	}
}
class T5
{
	public static void main(String[] args) throws IOException
	{
		X x = new X();
		x.m();
		System.out.println("normal flow....");
	}
}