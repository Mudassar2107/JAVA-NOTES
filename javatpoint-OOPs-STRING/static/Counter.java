// javaa program to illustrate the use of static variable which
// is shared with all objs
class Counter
{
	static int count = 0; // will get memory only once and retain its value
	
	Counter()
	{
		count++; // incrementing the value
		System.out.println(count);
	}
	public static void main(String[] args)
	{
		Counter c1 = new Counter();
		Counter c2 = new Counter();
		Counter c3 = new Counter();
		Counter c4 = new Counter();
		Counter c5 = new Counter();
	}
}