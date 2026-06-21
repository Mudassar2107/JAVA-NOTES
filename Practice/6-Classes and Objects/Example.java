class Box
{
	private int length, breadth, height;
	public void setDimension(int l, int b, int h)
	{
		length = l; breadth = b; height = h;
	}
	public void showDimension()
	{
		System.out.println("L= "+length);
		System.out.println("H= "+height);
		System.out.println("B= "+breadth);
	}
}
class Example
{
	public static void main(String[] args)
	{
		Box b = new Box();
		b.setDimension(10,20,30);
		b.showDimension();
		b = new Box();
		b.showDimension();
	}
}