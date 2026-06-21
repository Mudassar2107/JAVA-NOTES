//Since Java 8, we can have static method in interface.

interface Drawable
{
	void draw();
	static int cube(int x) {return x*x*x;}
}
class Circle implements Drawable
{
	public void draw() {System.out.println("drawing circle");}
}

class Test6
{
	public static void main(String[] args)
	{
		Drawable c = new Circle();
		c.draw();
		System.out.println(Drawable.cube(5));
	}
}