// Let's see a simple example of AWT where we are creating instance of Frame class.
// Here, we are showing Button component on the Frame.
import java.awt.*;
class Frst1
{
	Frst1()
	{
	Frame f = new Frame();
	Button b = new Button("click me");
	b.setBounds(30,50,80,30);
	f.add(b);
	f.setSize(300,300);
	f.setLayout(null);
	f.setVisible(true);
	}
	public static void main(String[] args)
	{
		Frst1 x = new Frst1(); 
	}
}