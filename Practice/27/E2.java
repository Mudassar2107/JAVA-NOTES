// java program to read data of various types of using scanner class.
import java.util.Scanner;
public class E2
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		// String input
		String name = sc.nextLine();
		
		// character input
		char gender = sc.next().charAt(0);
		
		// numerical data input
		// byte, short and float can be read
		// using similar-named fns.
		int age = sc.nextInt();
		long mobileNO = sc.nextLong();
		double cgpa = sc.nextDouble();
		
		// print the values to check if the input was correctly obtained.
		System.out.println("Name: "+name);
		System.out.println("Gender: "+gender);
		System.out.println("Age: "+age);
		System.out.println("Mobile Number: "+mobileNO);
		System.out.println("CGPA: "+cgpa);
	}
}