package com.csus.csc133;

public class StudentRunning extends Student{
	//constructor
	public StudentRunning() {
		setSweatingRate(getSweatingRate()*2); //sweating rate is 2 times regular student since they're running
		setName("StudentRunning"); //name set to class name
		
	}
	//methods
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		super.handleCollide(s);
		if(s instanceof StudentPlayer)
			GameModel.getGameModel().setMessage("Student has collided with running student.");
	}

}
