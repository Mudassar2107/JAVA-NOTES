import java.applet.Applet;
import java.awt.Graphics;

public class Example extends Applet
{
	public void paint(Graphics g)
	{
		String str = getParameter("message");
		g.drawString(str,50,50);
	}
}

//<applet code="Example.class" width="300" height="300">  
//<param name="message" value="Welcome to applet">  
//</applet>