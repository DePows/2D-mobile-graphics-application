package com.csus.csc133;

public class StudentAngry extends Student{
	//constructor
	public StudentAngry() {
		setName("StudentAngry"); //sets name to class name
		setTalkativeLevel(getTalkativeLevel()*2); //angry student talks twice as much
	}
	//methods
	public String toString() { //overwrites toString to be parent toString + special text
		return super.toString()+", \"I am angry!\"";
	}

	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		super.handleCollide(s);
		if(s instanceof StudentPlayer)
			GameModel.getGameModel().setMessage("Student has collided with angry student.");
	}
}
