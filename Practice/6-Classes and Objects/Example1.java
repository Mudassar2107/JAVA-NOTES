class Box1
{
	int length , breadth, height;
	public void setDimension(int l, int b, int h)
	{
		length=l; breadth=b; height=h;
	}
	public void showDimension()
	{
		System.out.println("Length= "+length);
		System.out.println("Breadth= "+breadth);
		System.out.println("Height= "+height);
	}
	public void product()
	{
		System.out.println("The area of a box: "+length*breadth*height);
	}
}

class Example1
{
	public static void main(String[] args)
	{
		Box1 b1 = new Box1();
		b1.setDimension(12,5,10);
		b1.showDimension();
		b1.product();
	}
}