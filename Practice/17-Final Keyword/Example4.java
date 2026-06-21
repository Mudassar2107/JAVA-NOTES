//Q) Is final method inherited?
//Ans) Yes.
class Board
{
	final void boardType()
	{
		System.out.println("Black Board");
	}
}
public class Example4 extends Board
{
	public static void main(String[] args)
	{
		Example4 e4 = new Example4();
		e4.boardType();
	}
}