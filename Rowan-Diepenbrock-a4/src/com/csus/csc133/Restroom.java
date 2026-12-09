package com.csus.csc133;

import com.codename1.charts.util.ColorUtil;
//import com.codename1.ui.Graphics;

public class Restroom extends Facility{
	//constructor
	public Restroom() {
		setName("Restroom"); //sets name to class name
		setSize(90); //sets size to 90
		setColor(ColorUtil.GREEN); //set color to green
	}
	//methods
	
	@Override
	public void handleCollide(Student s) {
		s.goToRestroom(); //calls the method to make the student go to the restroom when collided with restroom
		GameModel.getGameModel().setMessage(s.getName()+ " has collided with a restroom.");
	}
}
