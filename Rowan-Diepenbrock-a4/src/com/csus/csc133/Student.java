package com.csus.csc133;

import java.util.Random;

import com.codename1.charts.util.ColorUtil;
import com.codename1.ui.Graphics;
import com.codename1.ui.Transform;

public abstract class Student extends GameObject implements IMoveable{
	//fields
	private static final double DEFAULT_SPEED = 20.0;
	private static final double DEFAULT_TALKATIVELEVEL = 2.0;
	private double head = 0;
	private double speed = DEFAULT_SPEED;
	private double talkativeLevel = DEFAULT_TALKATIVELEVEL;
	private double timeRemain = 0;
	private double hydration = 150;
	private double waterIntake = 0;
	private double sweatingRate = 2.5;
	private double absenceTime = 0;
	private Random random;
	
	//constructor
	public Student(){ //initializes random, and also sets gives every student a random head at start
		random = new Random();
		randomHead();
		setSize(40+random.nextInt(21));
		// min + rand (max - min)
		// 40 + rand(60-40) = 40 + rand(20)
		setPX(0, getSize()/2, -getSize()/2);
		setPY(getSize()/2, -getSize()/2, -getSize()/2);
		}

	//methods
	public void randomHead() { //method to give a random head
		this.head = random.nextInt(360);
		rotate(0-head);
		//180 - head
		//180 + head
		//90 - head
		//90 + head
		//0 - head
		//0 + head
	}
	
	@Override
	public void draw(Graphics g, int mapX, int mapY) { //draw method for students, uses the translate method of drawing now
		
		Transform xForm = Transform.makeIdentity();
		Transform oldXForm = Transform.makeIdentity();
		rotate(180+getHead());
		//rotateForm = Transform.makeRotation((float)Math.toRadians(-getHead()),0,0);

		g.getTransform(xForm);
		oldXForm = xForm.copy();
		
		xForm.translate(mapX, mapY);
		xForm.concatenate(getTranslateForm());
		xForm.concatenate(getRotateForm());
		xForm.translate(-mapX, -mapY);
		
		g.setTransform(xForm);
		setDrawXForm(g);
		g.setColor(getColor());
		if(isSelected()) //if the student is selected, draws the AABB box 
			g.drawRect(-getSize()/2, -getSize()/2, getSize(), getSize());
			
		//int[] xPoints = {x-(length/2), x, x+(length/2)};
		//int[] yPoints = {y-(height/2), y+(height/2), y-(height/2)};
		g.drawPolygon(getPX(), getPY(), 3);
		
		g.setTransform(oldXForm);
	}
	
	@Override
	public void move(double elapsedTime) {
		if(getTimeRemain() > 0) { //check to see if student is talking before moving
			this.timeRemain -= 0.5 / elapsedTime;
			setColor(ColorUtil.rgb(255, 105, 180)); //if time remain is > 0 set color to pink
		}
		else {
			setTimeRemain(0);
			setColor(ColorUtil.rgb(255, 0, 0)); //if time remain is 0, set back to red
			double radians = Math.toRadians(head - 90); //these 3 lines execute the move
			//setX(getX() + Math.cos(radians)*speed * 1.0 / elapsedTime);
			//setY(getY() + Math.sin(radians)*speed * 1.0 / elapsedTime);
			double x = Math.cos(radians)*speed * 1.0 / elapsedTime;
			double y = Math.sin(radians)*speed * 1.0 / elapsedTime;
			getTranslateForm().translate((float)x,(float)y); //move via translation
			
			//if statements to prevent a student from moving outside the game bounds whenever moving
			if(getX() > GameModel.getGameModel().getWorldWidth()) {
				setX(GameModel.getGameModel().getWorldWidth());
				this.head+=180; //will make student turn around if they reach a world bound
				if(head>360) //makes sure that the head doesn't go over 360
					this.head = head-360;
				
			}
			if(getX() < 0){
				setX(0);
				
				this.head+=180;
				if(head>360)
					this.head = head-360;
			}
			if(getY() > (GameModel.getGameModel().getWorldHeight())) {
				setY(GameModel.getGameModel().getWorldHeight());
				this.head+=180;
				if(head>360)
					this.head = head-360;
			}
			if(getY() < 0) {
				setY(0);
				this.head+=180;
				if(head>360)
					this.head = head-360;
			}
		}
		this.hydration = hydration - sweatingRate * 0.5 / elapsedTime; //sets the hydration decreases by the sweating rate
	}
	
	public double getDefaultSpeed() { //returns the default speed
		return DEFAULT_SPEED;
	}
	public double getDefaultTalkativeLevel() { //returns the default talkative level
		return DEFAULT_TALKATIVELEVEL;
	}
	
	@Override
	public void handleCollide(Student s) { //handles collision between 2 students, i.e. sets the time remain to the max of the two for both students
		if(s instanceof StudentNonstop) {
			setTimeRemain(Math.max(getTalkativeLevel(), s.getTalkativeLevel()));
		}
		else {
			setTimeRemain(Math.max(getTalkativeLevel(), s.getTalkativeLevel()));
			s.setTimeRemain(Math.max(getTalkativeLevel(), s.getTalkativeLevel()));
		}
		GameModel.getGameModel().setMessage(getName()+" collided with "+ s.getName());
	}
	
	public void goToRestroom() { //set water intake to 0 after going to the restroom
		setWaterIntake(0);
	}
	
	public void drinkWater() { //set hydration to default (150) after drinking water and increase waterIntake by the change in hydration
		setWaterIntake(getWaterIntake() + (150-getHydration()));
		setHydration(150);
	}
	
	//the following methods get and set the various private variables
	public double getWaterIntake() {
		return waterIntake;
	}
	public void setWaterIntake(double newWaterIntake) {
		this.waterIntake = newWaterIntake;
	}
	public double getAbsenceTime() {
		return absenceTime;
	}
	public void setAbsenceTime(double newAbsenceTime) {
		this.absenceTime = newAbsenceTime;
	}
	public double getHydration() {
		return hydration;
	}
	public void setHydration(double newHydration) {
		this.hydration = newHydration;
	}
	public double getHead() {
		return head;
	}
	public void setHead(double newHead) {
		this.head = newHead;
	}
	public double getSpeed() {
		return speed;
	}
	public void setSpeed(double newSpeed) {
		this.speed = newSpeed;
	}
	public double getTalkativeLevel() {
		return talkativeLevel;
	}
	public void setTalkativeLevel(double newTalkativeLevel) {
		this.talkativeLevel = newTalkativeLevel;
	}
	public double getTimeRemain() {
		return timeRemain;
	}
	public void setTimeRemain(double newTimeRemain) {
		this.timeRemain = newTimeRemain;
	}
	public double getSweatingRate() {
		return sweatingRate;
	}
	public void setSweatingRate(double newSweatingRate) {
		this.sweatingRate = newSweatingRate;
	}
	
	//this method overwrites the toString by getting the parent toString and adding relevent info to it
	public String toString() {
		return super.toString() + ", head:"+Math.round(getHead())+", speed: "+Math.round(getSpeed())+
				", hydration: "+Math.round(getHydration())+", talkativeLevel: "+Math.round(getTalkativeLevel())+
				", timeRemain: "+Math.round(getTimeRemain());
	}
}
