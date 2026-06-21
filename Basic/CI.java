// Java Program to calculate Compound Interest.
public class CI
{
	public void calculate(int p,int t, double r,int n)
	{
		double amt = p * Math.pow(1 + (r/n), n*t);
		double ci = amt - p;
		System.out.println("Compound Interest after " +t+ "years: "+ci);
		System.out.println("Amt after " +t+ "years: "+amt);
	}
	public static void main(String[] args)
	{
		CI o = new CI();
		o.calculate(5000,4,2,12);
	}
}