package com.csus.csc133;

import com.codename1.ui.Graphics;

public class StudentCar extends Student{
	//constructor
	public StudentCar() {
		setSpeed(getSpeed()*5); //car is 5 times faster than walking
		setSweatingRate(0); //doesn't sweat because they aren't physically moving their body
		setName("StudentCar"); //sets name to class name

	}
	
	//methods

	//overwrites the move method with car specific one to make sure that the car only moves in one of two directions
	public void move(double elapsedTime) {
		// Step 1 Fix the head
		if(getHead() >= 0 && getHead() <= 179) { //make sure that the car is only facing one of two ways whether or not it moved
			setHead(90);
		}else {
			setHead(270);
		}
		// Step 2 move normal like the parents. super.move()
		super.move(elapsedTime);
		// Step 3 Fix the head
		if(getHead() >= 0 && getHead() <= 179) { //make sure that the car is only facing one of two ways whether or not it moved
			setHead(90);
		}else {
			setHead(270);
		}
	}
	
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		super.handleCollide(s);
		if(s instanceof StudentPlayer)
			GameModel.getGameModel().setMessage("Student has collided with student driving car.");
	}

}
