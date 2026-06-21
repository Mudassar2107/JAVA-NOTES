import java.applet.*;
import java.awt.*;
import java.awt.event.*;

public class Example extends Applet implements ActionListener
{
	Button b;
	
	public void init()
	{
		b = new Button("Click");
		b.setBounds(50,50,60,50);
		
		add(b);
		b.addActionListener(this);
	}
	
	public void actionPerformed(ActionEvent e)
	{
		AppletContext ct = getAppletContext();
		Applet a = ct.getApplet("app1");
		a.setBackground(Color.yellow);
	}
}

//<applet code="Example.class" width="150" height="150" name="app1"> </applet>