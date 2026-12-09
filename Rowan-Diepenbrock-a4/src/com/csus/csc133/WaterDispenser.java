package com.csus.csc133;

import com.codename1.charts.util.ColorUtil;
import com.codename1.ui.Graphics;
import com.codename1.ui.Transform;

public class WaterDispenser extends Facility{
	//constructor
	public WaterDispenser() {
		setName("WaterDispenser"); //sets name to class name
		setSize(40); //sets size to 40
		setColor(ColorUtil.BLUE);
	}
	//methods
	@Override
	public void draw(Graphics g, int x, int y) { //uses the translate method of drawing now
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
		g.fillArc(-(getSize()/2), -(getSize()/2), getSize(), getSize(), 0, 360);
		
		g.setColor(ColorUtil.rgb(255,0,0));
		if(isSelected()) //if the student is selected, draws the AABB box 
			g.drawRect(-getSize()/2, -getSize()/2, getSize(), getSize());
		
		g.setTransform(oldXForm);
	}
	
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		s.drinkWater();
		GameModel.getGameModel().setMessage(s.getName()+ " has collided with a water dispenser.");
	}
}
