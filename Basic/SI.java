// Java Program to calculate simple interest
import java.util.Scanner;
public class SI
{
	public static void main(String[] args)
	{
		float p,r,t,si;
		Scanner x = new Scanner(System.in);
		System.out.println("Enter the Principal: ");
		p = x.nextFloat();
		System.out.println("Enter the Rate of interest: ");
		r = x.nextFloat();
		System.out.println("Enter the time: ");
		t = x.nextFloat();
		x.close();
		si = (p*r*t)/100;
		System.out.println("Simple Interest is: "+si);
	}
}