import java.applet.*;
import java.awt.event.*;
import java.awt.*;
// <applet code="E1" width="400" height="300"> </applet>
public class E1 extends Applet
{
	Label l1,l2,l3;
	TextField t1,t2;
	Button b1;
	public void init()
	{
		l1=new Label("First Number");
		l2=new Label("Second Number");
		l3=new Label();
		t1=new TextField();
		t2=new TextField();
		b1=new Button("Multiply");
		setLayout(null);
		l1.setBounds(30,50,100,20);
		l2.setBounds(30,100,100,20);
		t1.setBounds(150,50,100,20);
		t2.setBounds(150,100,100,20);
		b1.setBounds(100,150,80,20);
		l3.setBounds(30,180,100,20);
		add(l1);
		add(t1);
		add(l2);
		add(t2);
		add(b1);
		add(l3);
		b1.addActionListener(new MyHandler());
	}
	public class MyHandler implements ActionListener
	{
		public void actionPerformed(ActionEvent e)
		{
			int x,y,p;
			x=Integer.parseInt(t1.getText());
			y=Integer.parseInt(t2.getText());
			p=x*y;
			l3.setText("Product "+p);
		}
	}
	
}