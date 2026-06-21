// creating the custom wrapper class
class E
{
	private int i;
	E() {}
	E(int i) {this.i=i;}
	
	public int getValue() {return i;}
	
	public void setValue(int i) {this.i=i;}
	
	@Override
	public String toString()
	{
		return Integer.toString(i);
	}
}

public class Example4
{
	public static void main(String[] args)
	{
		E e = new E(50);
		System.out.println(e);
	}
}