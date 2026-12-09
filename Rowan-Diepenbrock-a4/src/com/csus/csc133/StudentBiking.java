package com.csus.csc133;

public class StudentBiking extends Student{
	//constructor
	public StudentBiking() {
		setSpeed(getSpeed()*3); //bike is 3 times faster than default walking speed
		setSweatingRate(getSweatingRate()*2); //sweats 2 times faster due to physical exercise
		setName("StudentBiking"); //sets name to class name
		
	}
	//methods
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		super.handleCollide(s);
		if(s instanceof StudentPlayer)
			GameModel.getGameModel().setMessage("Student has collided with student riding bike.");
	}

}
