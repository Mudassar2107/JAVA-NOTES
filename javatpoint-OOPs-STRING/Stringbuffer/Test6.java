//StringBuffer capacity() Method
class Test6
{
	public static void main(String[] args)
	{
		StringBuffer sb = new StringBuffer();
		System.out.println(sb.capacity()); //default 16
		sb.append("Hello");
		System.out.println(sb.capacity()); // now 16
		sb.append("apple is my favourite fruit");
		System.out.println(sb.capacity());
	}
}