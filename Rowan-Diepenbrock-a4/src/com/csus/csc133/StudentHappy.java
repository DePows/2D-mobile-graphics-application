package com.csus.csc133;

import java.util.Random;

public class StudentHappy extends Student{
	//fields
	
	//constructor
	public StudentHappy() {
		setName("StudentHappy"); //sets name to class name
	}
	
	//methods
	
	//overwrites parent toString to add extra info to it
	public String toString() {
		return super.toString()+", \"I am happy!\"";
	}
	
	//overwrites parent move method for special version that will sometimes make the student "jump"
	@Override
	public void move(double elapsedTime) {
		//elapsedTime = 1/GameModel.getGameModel().getFrameTime();
		Random random = new Random();
		if((random.nextInt(6))==5) { //calculates a probability, if it happens, the student will jump(speed*10) until next move
			setSpeed(getSpeed()*10);
		}
		super.move(elapsedTime);
		setSpeed(getDefaultSpeed()); //sets speed back to normal if the student had jumped
	}
	
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		super.handleCollide(s);
		if(s instanceof StudentPlayer)
			GameModel.getGameModel().setMessage("Student has collided with happy student.");
	}

}
