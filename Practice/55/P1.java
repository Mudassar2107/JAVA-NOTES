import java.applet.Applet;
import java.awt.*;
/* 
<applet code="P1" width="500" height="300">
<param name="name" value="Mudassar Sayeed" />
<param name="age" value="21" />
</applet>
*/

public class P1 extends Applet
{
	String n;
	String a;
	public void init()
	{
		n = getParameter("name");
		a = getParameter("age");
	}
	public void paint(Graphics g)
	{
		g.drawString("Name is: " + n,20,20);
		g.drawString("Age is: " +a,20,40);
	}
}