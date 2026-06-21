// Conversion without using parseInt.
public class BD1
{
	public int BinaryToDecimal(int binaryNumber)
	{
		int decimal = 0;
		int p = 0;
		while(true)
		{
			
			if (binaryNumber == 0)
			{
				break;
			}
		else
		{
			int temp = binaryNumber%10;
			decimal +=temp*Math.pow(2,p);
			binaryNumber = binaryNumber/10;
			p++;
		}
		}
		return decimal;
	}
	
	public static void main(String[] args)
	{
		BD1 o = new BD1();
		System.out.println("110 --> "+o.BinaryToDecimal(110));
		System.out.println("1101 --> "+o.BinaryToDecimal(1101));
		System.out.println("100 --> "+o.BinaryToDecimal(100));
		System.out.println("110111 --> "+o.BinaryToDecimal(110111));
	}
}