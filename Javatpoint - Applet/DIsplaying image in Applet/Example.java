import java.awt.*;
import java.applet.*;

public class Example extends Applet
{
	Image picture;
	
	public void init()
	{
		picture = getImage(getDocumentBase(),"sonoo.jpg");
	}
	
	public void paint(Graphics g)
	{
		g.drawImage(picture,30,30,this);
	}
}

//<applet code="Example.class" width="300" height="300"> </applet>