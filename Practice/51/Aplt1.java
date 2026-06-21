// a hello world applet
import java.applet.Applet;
import java.awt.Graphics;

// <applet code="Aplt1" width=200 height=60>
// </applet>

// class extends Applet
public class Aplt1 extends Applet
{
	// Overriding paint() method
	@Override
	public void paint(Graphics g)
	{
		g.drawString("Hello World",20,20);
	}
}