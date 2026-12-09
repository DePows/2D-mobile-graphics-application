package com.csus.csc133;

public class Lecture {
	//fields
	private double time;
	private String hallName;
	private boolean started;
	//private boolean reachedLecture; //boolean var to keep track of whether or not the player reached the lecture hall
	//constructor
	public Lecture() { //initializes the private variables for their default properties
		this.time=0;
		//this.reachedLecture = false;
	}
	
	//methods for lecture
	public void lectureStart(int duration) {
		this.time = duration; //when lecture starts, time will be set to some positive value (duration)
		this.started = true;
	}
	public void endLecture() {
		this.time = 0; //sets the lecture time to zero to signify that the lecture ended
		started = false;
	}
	public void decTime(double elapsedTime) {
		if(time > 0) {
			this.time-= 0.5 / elapsedTime; //decrease the lecture time
		}
	}
	public double getLectureTime() {
		return time; //returns lecture time
	}
	public void assignHall(String newHallName) {
		this.hallName = newHallName; //assigns a name to a lecture hall
	}
	public String getCurrentLectHallName() {
		return hallName; //returns the hall name to be used by LectureHall class for printing
	}
	//don't think i need these anymore
	/*public void reachedLecture() { //sets the reached lecture var to true, to be done when student reaches the hall
		this.reachedLecture = true;
	}*/
	/*public boolean getReachedLectStatus() { //returns the status of the boolean variable
		return reachedLecture;
	}*/
	public boolean getStarted() {
		return started;
	}
}
