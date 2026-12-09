package com.csus.csc133;

import com.codename1.charts.util.ColorUtil;
//import com.codename1.ui.Graphics;
import com.codename1.ui.Graphics;
import com.codename1.ui.Transform;

public class LectureHall extends Facility{
	//fields
	private Lecture currentLecture = new Lecture();
	private String hallName;
	//constructor
	public LectureHall(String hallName) {
		this.hallName = hallName;
		setName("LectureHall");	//sets name to class name
		currentLecture.assignHall("No Hall"); //sets the default name of the lectureHall
		setSize(90); //sets size to 90
		setColor(ColorUtil.BLUE);
	}
	
	//methods
	@Override
	public void draw(Graphics g, int x, int y) { //uses the translate method of drawing now
		Transform xForm = Transform.makeIdentity();
		Transform oldXForm = Transform.makeIdentity();

		g.getTransform(xForm);
		oldXForm = xForm.copy();
		
		xForm.translate(x, y);
		xForm.concatenate(getTranslateForm());
		xForm.concatenate(getRotateForm());
		xForm.scale(1.0f,-1.0f); //invert facility object
		xForm.translate(-x, -y);
		
		g.setTransform(xForm);
		setDrawXForm(g);
		g.setColor(getColor());
		g.fillRect(-(getSize()/2), -(getSize()/2), getSize(), getSize());
		g.drawString(hallName, -getSize()/2, +50);
		g.setColor(ColorUtil.rgb(255,0,0));
		if(isSelected()) //if the student is selected, draws the AABB box 
			g.drawRect(-getSize()/2, -getSize()/2, getSize(), getSize());
		
		g.setTransform(oldXForm);
	
		//g.setColor(ColorUtil.BLUE);
		
	}
	public String toString() { //overwrites the toString to add onto the previous version with extra info
		if(currentLecture.getLectureTime() != 0) {
			return super.toString()+", "+currentLecture.getCurrentLectHallName()+", Current Lecture: "+currentLecture.getLectureTime();
		}else {
			return super.toString()+", "+currentLecture.getCurrentLectHallName()+", Current Lecture: "+null;
		}
	}
	
	public String getHallName() { //returns the hall name of the lectureHall instance
		return hallName;
	}
	
	public Lecture getLecture() { //returns the current lecture instance
		return currentLecture;
	}
	
	@Override
	public void handleCollide(Student s) { //handles collision with the hall
		
		if(s instanceof StudentPlayer && currentLecture.getLectureTime()>0 && currentLecture.getCurrentLectHallName() == getHallName()) { //if the collided student is the player, the lecture hasn't ended, and the lectureHall being collided   
			currentLecture.endLecture();																							 //with has the same name as the one that the lecture is in, then end the lecture and print some text.
			GameModel.getGameModel().setMessage("Student has collided with the lecture hall with ongoing lecture. Lecture time reset, absence avoided.");
			System.out.println("Player has collided with the lecture hall, and the current lecture has ended.");
			
		}
		GameModel.getGameModel().setMessage(s.getName() + " collided with lecture hall: "+hallName);
		
	}

	public void setCurrentLecture(Lecture lecture) {
		currentLecture = lecture;
	}
	
	
}
