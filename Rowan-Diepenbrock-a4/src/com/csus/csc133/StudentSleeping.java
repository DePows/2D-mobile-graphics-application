package com.csus.csc133;

public class StudentSleeping extends Student{
	//constructor
	public StudentSleeping() {
		setName("StudentSleeping"); //sets name to class name
		setSweatingRate(0);
	}
	//methods
	//overwrites parent toString to add extra info
	public String toString() {
		return super.toString()+", \"zzzZZZ!\"";
	}
	
	@Override
	public void move(double elapsedTime) {
		//does nothing because asleep, if you bump into them i guess you can still do time remain functionality
		if(getTimeRemain() > 0) {
			setTimeRemain(getTimeRemain()-1);
		}
	}
	
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		super.handleCollide(s);
		if(s instanceof StudentPlayer)
			GameModel.getGameModel().setMessage("Student has collided with sleeping student.");
	}

}
