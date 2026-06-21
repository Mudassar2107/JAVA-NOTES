import java.util.Scanner;
public class A1
{
	public static void main(String[] args)
	{
		int n1, n2, sum;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 1st number: ");
		n1=sc.nextInt();
		
		System.out.println("Enter 2sd number: ");
		n2=sc.nextInt();
		
		sc.close();
		sum = n1 + n2;
		System.out.println("Sum of these numbers: "+sum);
	}
}