package com.renkai.javatraining;

import java.applet.*;
import java.awt.*;
import java.awt.Color;

public class A3 extends Applet
{
	public void paint( Graphics g )
	{
		g.drawString("Hello Java",50,50);
		g.setColor(Color.ORANGE);
		g.drawOval(50,10,100,60);
	}

}
