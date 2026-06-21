public class Example2
{
	public static void main(String[] args)
	{
		double a = 30;
		
		// converting values to radian
		double b = Math.toRadians(a);
		
		// return the trigo sine of a
		System.out.println("sine value of a is: " +Math.sin(a));
		
		// return the trigo tangent value of a
		System.out.println("tangent value of a is: " +Math.tan(a));
		
		// return the trigo cosine value of a
		System.out.println("cosine value of a is: " +Math.cos(a));
		
		// return the trigo arc sine of a
		System.out.println("sine value of a is: " +Math.asin(a));
		
		// return the trigo arc cosine value of a
		System.out.println("cosine value of a is: " +Math.acos(a));
		
		// return the trigo arc tangent value of a 
		System.out.println("tangent value of a is: " +Math.atan(a));
		
		// return the hyperbolic sine of a 
		System.out.println("sine value of a is: " +Math.sinh(a));
		
		// return the hyperbolic cosine of a 
		System.out.println("cosine value of a is: " +Math.cosh(a));
		
		// return the hyperbolic tangent value of a
		System.out.println("tangent value of a is: " +Math.tanh(a));
	}
}