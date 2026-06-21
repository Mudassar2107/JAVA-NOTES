//Access Outer Class From Inner Class
//One advantage of inner classes, is that they can access attributes and methods of the outer class.
class O2
{
	int x = 54;
	class I2
	{
	public int myI()
	{return x;}
	}
}
public class N4
{
	public static void main(String[] args)
	{
		O2 o = new O2();
		O2.I2 i = o.new I2();
		System.out.println(i.myI());
	}
}