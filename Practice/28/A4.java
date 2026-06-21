// java program to illustrate creating an array of
// objs

class Student
{
	public int roll_no;
	public String name;
	Student(int roll_no, String name)
	{
		this.roll_no = roll_no;
		this.name = name;
	}
}

// Elements of the array are objs of a class Student.
public class A4
{
	public static void main(String[] args)
	{
		// declares an Array of integers.
		Student[] ar;
	    
		// allocating memory for 6 objs of type Student.
		ar = new Student[6];
		
		// initializing the values.
		ar[0] = new Student(1, "Mudassar");
		ar[1] = new Student(2, "Fahmida");
		ar[2] = new Student(3, "Ajaz");
		ar[3] = new Student(4, "Arkam");
        ar[4] = new Student(5, "Barkat");
        ar[5] = new Student(6, "Malak");
        // accessing the elements of the specified array
        for (int i = 0; i < 6; i++)
        System.out.println("Element at " + i + " : " + ar[i].roll_no +" " + ar[i].name);		
	}
}