//Program to create a box
class Box
{
	private int length;
	private int breadth;
	private int heigth;
	public void setDimensions(int l, int b, int h)
	{
		length=l;
		breadth=b;
		heigth=h;
	}
	public void showDimensions()
	{
		//System.out.println(length*breadth*heigth);
		//System.out.println("Length= "+length);
		//System.out.println("Breadth= "+breadth);
		//System.out.println("Heigth= "+heigth);
		//public static void main(String[] args)
		
		//Box b1 = new Box();
		//b1.setDimensions(15,10,4);
		//b1.showDimensions();

	}
}

class Example19
{
	public static void main(String[] args)
	{
		Box b1 = new Box();
		b1.setDimensions(15,10,4);
		b1.showDimensions();
	}
}