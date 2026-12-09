package com.csus.csc133;

public class StudentFriendly extends Student{
	//constructor
	public StudentFriendly() {
		setTalkativeLevel(getTalkativeLevel()/2); //friendly so talks twice as much
		setName("StudentFriendly"); //sets name to class name
		
	}
	//methods
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		super.handleCollide(s);
		if(s instanceof StudentPlayer)
			GameModel.getGameModel().setMessage("Student has collided with friendly student.");
	}

}
