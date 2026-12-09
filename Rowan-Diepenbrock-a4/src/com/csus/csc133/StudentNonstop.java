package com.csus.csc133;

public class StudentNonstop extends Student{
	//fields
	
	//constructor
	public StudentNonstop() {
		setName("StudentNonstop"); //sets name to class name
		
	}
	
	//methods
	
	//this handle collide method will stay empty since the student doesn't stop when collided with
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		setTimeRemain(0); //a catch before and after the collide call to make sure the non-stop student doesn't stop
		super.handleCollide(s);
		setTimeRemain(0);
		if(s instanceof StudentPlayer)
			GameModel.getGameModel().setMessage("Student has collided with non-stop student.");
	}

}
