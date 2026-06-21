class Mydt<A>
{
	A i;
	public void add(A i1)
	{ i = i1; }
	public A get()
	{ return(i); }
}

public class GC
{
	public static void main(String[] args)
	{
		Mydt<Integer> m1 = new Mydt<Integer>();
		Mydt<String> m2 = new Mydt<String>();
		m1.add(45);
		m2.add("Mudassar");
		System.out.println("m1=" + m1.get() + "m2=" + m2.get());
	}
}