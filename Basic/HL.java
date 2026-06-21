// Program to Find HCF and LCM of Two Numbers in Java.

import java.util.Scanner;
public class HL
{
	public static void main(String[] args)
	{
		int t1,t2,n1,n2,t,hcf,lcm;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter 1st number: ");
		n1=sc.nextInt();
		
		System.out.println("Enter 2nd number: ");
		n2=sc.nextInt();
		sc.close();
		
		t1=n1;
		t2=n2;
		
		while(t2 !=0)
		{
			t=t2;
			t2=t1%t2;
			t1=t;
		}
		hcf=t1;
		lcm=(n1*n2)/hcf;
		
		System.out.println("HCF of input numbers: "+hcf);
		System.out.println("LCM of input numbers: "+lcm);
	}
}