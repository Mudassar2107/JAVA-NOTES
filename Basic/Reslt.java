//  Program to display the grade of student.
import java.util.Scanner;

public class Reslt
{
	public static void main(String[] args)
	{
		// this program assumes that the student has 6 subjects,
		int marks[] = new int[6];
		int i;
		float total=0, avg;
		Scanner s = new Scanner(System.in);
		
		for(i=0; i<6; i++)
		{
			System.out.println("Enter marks of subject"+(i+1)+":");
			marks[i] = s.nextInt();
			total = total+marks[i];
		}
		s.close();
		// calculating avg here
		avg = total/6;
		System.out.println("The student Grade is: ");
		
		if(avg>=80)
		{
			System.out.println("A");
		}
		else if(avg>=60 && avg<80)
		{
			System.out.println("B");
		}
		else if(avg>=40 && avg<60)
		{
			System.out.println("C");
		}
		else
		{
			System.out.println("D");
		}
	}
}