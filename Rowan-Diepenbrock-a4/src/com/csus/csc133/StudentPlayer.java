package com.csus.csc133;

import com.codename1.ui.Graphics;
import com.codename1.ui.Transform;

public class StudentPlayer extends Student{
	//fields
	private static StudentPlayer player;
	
	//constructor
	private StudentPlayer() {
		setName("StudentPlayer"); //sets name to class name
		setSpeed(55.0); //changed the player speed so that the game is easier to test, and to make sure you can get to places in a reasonable time
	}
	
	//methods
	public static StudentPlayer getPlayer() { //singleton implementation
		if(player == null) {
			player = new StudentPlayer();
		}
		return player;
	}
	
	//overwrites student draw to make the player's filled
	@Override
	public void draw(Graphics g, int x, int y) { //uses the translate method of drawing now
		Transform xForm = Transform.makeIdentity();
		Transform oldXForm = Transform.makeIdentity();
		
		rotate(180+getHead());
		
		g.getTransform(xForm);
		oldXForm = xForm.copy();
		
		xForm.translate(x, y);
		xForm.concatenate(getTranslateForm());
		xForm.concatenate(getRotateForm());
		xForm.translate(-x, -y);
		
		g.setTransform(xForm);
		setDrawXForm(g);
		g.setColor(getColor());
		if(isSelected()) //if the student is selected, draws the AABB box 
			g.drawRect(-getSize()/2, -getSize()/2, getSize(), getSize());
			
		//int[] xPoints = {x-(length/2), x, x+(length/2)};
		//int[] yPoints = {y-(height/2), y+(height/2), y-(height/2)};
		g.fillPolygon(getPX(), getPY(), 3);
		
		g.setTransform(oldXForm);
		
	}
	
	//overwrites the parent toString to be parent toString + special info
	public String toString() {
		return super.toString()+", Absence: "+getAbsenceTime()+", WaterIntake: "+getWaterIntake();
	}
	
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		super.handleCollide(s);
	}
	
	public void move(double elapsedTime) {
		if(getTimeRemain()>0) {
			GameModel.getGameModel().setStopped(true);
		}
		else {
			GameModel.getGameModel().setStopped(false);
		}
		super.move(elapsedTime);
	}
	
	@Override
	public void randomHead() {
		
	}
	
	public void startMoving() {
		setSpeed(55.0);
		System.out.println("Player has started moving.");
		System.out.println("Current speed: "+ getSpeed());
		GameModel.getGameModel().setMessage("Player has started moving. Current Speed: "+ getSpeed());
	}
	
	public void stopMoving() {
		setSpeed(0);
		System.out.println("Player has stopped moving.");
		System.out.println("Current speed: "+ getSpeed());
		GameModel.getGameModel().setMessage("Player has stopped moving. Current Speed: "+ getSpeed());
	}
	
	public void turnLeft() {
		if(getHead()==360) {
			setHead(5);
		}
		else {
			setHead(getHead()+5);
		}
		System.out.println("Player has turned left.");
		System.out.println("Current head: "+ getHead());
		GameModel.getGameModel().setMessage("Player has turned left. Current head: "+ getHead());
	}
	
	public void turnRight() {
		if(getHead()==0) {
			setHead(355);
		}
		else {
			setHead(getHead()-5);
		}
		System.out.println("Player has turned right.");
		System.out.println("Current head: "+ getHead());
		GameModel.getGameModel().setMessage("Player has turned right. Current head: "+ getHead());
	}

}
