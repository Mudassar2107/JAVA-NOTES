// Program to find largest number among three numbers using nested if.
public class Nb1
{
	public static void main(String[] args)
	{
		int a=50,b=95,c=120;
		
		if(a>=b)
		{
			if(a>=c)
			// this will only execute if conditions given in both
			// the if blocks are true, which means a is greater
			// than b and c.
			System.out.println(a+" is the largest nested");
			
			else
			// this will only execute if conditions in outer if
			// is true and condition in inner if is false. which
			// means a is greater than b but less than c.
			// which means c is the largest.
			
			System.out.println(b+" is the largest number");
		}
		else
		{
			if(b>=c)
			// this will execute if the conditions in outer if is false
			// and inner if is true which means c is greater than a
			// but b is greater than c. that means b is largest.
			System.out.println(b+" is the largest nested");	
			
			else
			// this will execute if the conditions in outer if is false
			// and inner if is false which means c is greater than a
			// and b. that means b is largest.
			System.out.println(c+" is the largest nested");		
		}
	}
}