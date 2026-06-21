// Java Program to find area of Geometric figures using method Overloading.
class Geo
{
	void calculateArea(int x)
	{
		System.out.println("Area of the square: "+x*x+" sq units");
	}
	void calculateArea(int x, int y)
	{
		System.out.println("Area of the rectangle: "+x*y+" sq units");
	}
	void calculateArea(double r)
	{
		double area = 3.14*r*r;
		System.out.println("Area of the circle: "+area+" sq units");
	}
	public static void main(String[] args)
	{
		Geo obj= new Geo();
		
		// this statement will call the first area() method
		// bcuz we are passing only one argument with
		//the 'f' suffix. f is used to denote the float numbers
		
		obj.calculateArea(60);
		
		// this will call the 2nd method bcuz we are passing 
		// two arguments and only 2nd method has two arguments.
		
		obj.calculateArea(15,25);
		
		// this will the 3rd method bcuz we are passing r 
		// value only.
		
		obj.calculateArea(7.0);
	}
}