class O1
{
	int x = 85;
	
	class I1
	{
		int y = 65;
	}
}

public class N3
{
	public static void main(String[] args)
	{
		O1 myo = new O1();
		O1.I1 myi = myo.new I1();
		System.out.println(myi.y + myo.x);
	}
}