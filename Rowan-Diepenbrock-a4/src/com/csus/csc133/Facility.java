package com.csus.csc133;

import com.codename1.charts.util.ColorUtil;
import com.codename1.ui.Graphics;
import com.codename1.ui.Transform;

public abstract class Facility extends GameObject{
	//an abstract class to organize certain objects
	public void draw(Graphics g, int x, int y) { //uses the translate method of drawing now
		//x += getX();
		//y += getY();
		
		Transform xForm = Transform.makeIdentity();
		Transform oldXForm = Transform.makeIdentity();

		g.getTransform(xForm);
		oldXForm = xForm.copy();
		
		xForm.translate(x, y);
		xForm.concatenate(getTranslateForm());
		xForm.concatenate(getRotateForm());
		xForm.scale(1.0f,-1.0f); //invert facility object
		xForm.translate(-x, -y);

		g.setTransform(xForm);
		setDrawXForm(g);
		g.setColor(getColor());
		g.fillRect(-(getSize()/2), -(getSize()/2), getSize(), getSize());
		g.setColor(ColorUtil.rgb(255,0,0));
		if(isSelected()) //if the student is selected, draws the AABB box 
			g.drawRect(-getSize()/2, -getSize()/2, getSize(), getSize());
		
		g.setTransform(oldXForm);
	}
}
