package com.csus.csc133;

//import com.codename1.ui.Graphics;

public class StudentConfused extends Student{
	//constructor
	public StudentConfused() {
		setName("StudentConfused"); //sets name to class name
	}
	
	//methods
	
	//overwrites parent move method with specialized one that randomizes the student head before every movement
	public void move(double elapsedTime) {
		randomHead(); //assigns a random head before and after the move
		super.move(elapsedTime);
		randomHead();
	}
	/*@Override
	public void draw(Graphics g, int x, int y) {
		super.draw(g, x, y);
		g.drawString(getName(), (int)getX()+x-50, (int)getY()+y+50);
	}*/
	
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		super.handleCollide(s);
		GameModel.getGameModel().setMessage("Student has collided with confused student.");
	}

}
