// Program to find the average of numbers using array.
public class AA
{
	public static void main(String[] args)
	{
		double[] arr = {20,14,92,18.5,205,15.8};
		double total = 0;
		
		for(int i=0; i<arr.length; i++)
		{
			total = total + arr[i];
		}
		
		//arr.length returns the number of elements
		// present in the array
		
		double avg = total/arr.length;
		
		// this is used for displaying the formatted output
		// if you give %.4f the output would have 4 digits
		// after decimal point.
		
		System.out.format("The average is: %.3f",avg);
	}
}