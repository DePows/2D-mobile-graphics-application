package com.csus.csc133;

import java.util.Observable;
import java.util.Random;

import com.codename1.ui.Command;
import com.codename1.ui.Dialog;
import com.codename1.ui.Display;
import com.codename1.ui.TextField;
import com.codename1.ui.Transform;
import com.codename1.ui.Transform.NotInvertibleException;

public class GameModel extends Observable{
	//fields
	//private static final int WORLD_WIDTH = 1024;
	//private static final int WORLD_HEIGHT = 768;
	private int worldWidth;
	private int worldHeight;
	private double gameTime;
	private Lecture lecture;
	private GameObjectCollection gameObjVec = new GameObjectCollection();
	private IIterator objElements;
	private Random random = new Random();
	private boolean gameOver;
	//private ViewMessage messageObserver;
	//private ViewMap mapObserver;
	//private ViewStatus statusObserver;
	private String message = "";
	private static GameModel gameModel;
	private String[] hallNames1 = {"Douglass 103", "Seqoia 201", "Riverside 107", "Alpine 215"};
	private String[] hallNames2 = {"Mariposa 205", "Brighton 115", "Mendocino 1003", "Benicia 1025"};
	private String[] hallNames3 = {"Kadema 145", "Calaveras 107", "Solano 310", "Shasta 220"};
	private double frameTime;
	private boolean stopped;
	private boolean playMode;
	private String pP = "Pause";
	private LectureHall hall1;
	private LectureHall hall2;
	private LectureHall hall3;
	private int count = 1;
	private double pointerX;
	private double pointerY;
	private boolean changePos;
	
	public static GameModel getGameModel() { //I want to make sure there is only one gamemodel instance, so i'm implementing it similarly to singleton
		if(gameModel == null) {
			gameModel = new GameModel();
		}
		return gameModel;
		
	}
	
	public void init(){ //initializes relevant info at game start like the object vector and random positions.
		gameTime = 0;
		gameOver = false;
		setMessage("Game Start!");
		playMode = true;
		changePos = false;
		
		int randName1 = random.nextInt(hallNames1.length);
		int randName2 = random.nextInt(hallNames2.length);
		int randName3 = random.nextInt(hallNames3.length);
		
		gameObjVec.add(StudentPlayer.getPlayer()); //singleton design pattern call
		gameObjVec.add(new StudentWithStrategy()); //the 3 studentWithStrat objects
		gameObjVec.add(new StudentWithStrategy());
		gameObjVec.add(new StudentWithStrategy());
		for(int i=0; i < (1+random.nextInt(2)); i++) gameObjVec.add(new StudentAngry()); //the following are for the 1-2 for each student
		for(int i=0; i < (1+random.nextInt(2)); i++) gameObjVec.add(new StudentBiking());
		for(int i=0; i < (1+random.nextInt(2)); i++) gameObjVec.add(new StudentCar());
		for(int i=0; i < (1+random.nextInt(2)); i++) gameObjVec.add(new StudentConfused());
		for(int i=0; i < (1+random.nextInt(2)); i++) gameObjVec.add(new StudentFriendly());
		for(int i=0; i < (1+random.nextInt(2)); i++) gameObjVec.add(new StudentHappy());
		for(int i=0; i < (1+random.nextInt(2)); i++) gameObjVec.add(new StudentNonstop());
		for(int i=0; i < (1+random.nextInt(2)); i++) gameObjVec.add(new StudentSleeping());
		for(int i=0; i < (1+random.nextInt(2)); i++) gameObjVec.add(new StudentRunning());
		gameObjVec.add(new LectureHall(hallNames1[randName1])); //three lecture halls, each with a random different name
		gameObjVec.add(new LectureHall(hallNames2[randName2]));
		gameObjVec.add(new LectureHall(hallNames3[randName3]));
		for(int i=0; i < (2+random.nextInt(3)); i++) gameObjVec.add(new Restroom()); //2-4 of restrooms and water dispensers
		for(int i=0; i < (2+random.nextInt(3)); i++) gameObjVec.add(new WaterDispenser());
		
		objElements = gameObjVec.getIterator();
		System.out.println("W " + worldWidth + " , " + worldHeight);
		while(objElements.hasNext()) {
			GameObject obj = (GameObject)objElements.getNext();
			obj.randomCord(worldWidth, worldHeight);
			
			if(obj instanceof LectureHall) {
				lecture = ((LectureHall) obj).getLecture(); //sets the lecture variable to the current instance initialized in lectureHall
				//assign three lectureHall objects to the ones in the collection
				switch(count) {
				case 1:
					hall1 = (LectureHall)obj;
					count++;
					break;
				case 2:
					hall2 = (LectureHall)obj;
					count++;
					break;
				case 3:
					hall3 = (LectureHall)obj;
					count++;
					break;
				case 4:
					count = 0;
				}
			}
		}
	}
	
	//method for handling a mouse click/screen touch
	public void pointerPressed(float[]pts, int absX, int absY) {
		this.pointerX = pts[0];
		this.pointerY = pts[1];
		objElements = gameObjVec.getIterator();
		while(objElements.hasNext()) {
			GameObject obj = (GameObject)objElements.getNext();
			if(obj.contain(pts, absX, absY)) { //if object contains pointer x and y, set it to selected
				obj.setSelected(true);
				//System.out.println("object selected");
			}
			else if(obj.contain(pts, absX, absY)==false && changePos==false){ //if doesn't contain x and y of pointer and the change 
				obj.setSelected(false);								//position button hasn't been pressed, set unselect the object
			}
			if(changePos && obj.isSelected()) { //if the object is selected and the change pos button was pressed, change pos to the pointer x and y
				try{ 
					float[] ptInv = {0,0};
					Transform inverse = Transform.makeIdentity();
					obj.getDrawXForm().getInverse(inverse);
					inverse.transformPoint(pts,ptInv);
					ptInv[0] -= absX; ptInv[1] -= absY;
					obj.getRotateForm().transformPoint(ptInv,ptInv); //basically cancel the rotation to make the setX and setY work
					obj.setX(obj.getX()+ptInv[0]);
					if(obj instanceof Student)
						obj.setY(obj.getY()+ptInv[1]);
					else
						obj.setY(obj.getY()-ptInv[1]);
					changePos = false;
				}catch(NotInvertibleException e) {
				e.getStackTrace();}
			}
			setChanged();
			notifyObservers();
		}
	}
	
	
	//no longer needed in as of A3
	public void pretendLectureHallCollide(StudentPlayer s) { //pretends there is a collision between player and lectureHall
		objElements = gameObjVec.getIterator();
		while(objElements.hasNext()) {
			GameObject obj = (GameObject)objElements.getNext();
			if(obj instanceof LectureHall) {
				obj.handleCollide(s);
				setMessage("Student has collided with the lecture hall. Lecture time reset, absence avoided.");
				
			}
		}		
	}
	//some getters and setters
	public void setStopped(boolean value) {
		this.stopped = value;
	}
	public boolean getStopped() {
		return stopped;
	}
	public String getPPButtonTxt() { 
		return pP;
	}
	public void setPPButtonTxt(String newPP) { 
		this.pP = newPP;
	}
	public String getMessage() { 
		return message;
	}
	public void setMessage(String newMessage) { 
		this.message = newMessage;
	}
	public GameObjectCollection getGameObjCollection() {
		return gameObjVec;
	}
	public double getLectureTime() {
		if(lecture != null)
			return lecture.getLectureTime();
		else
			return 0;
	}
	public String getLectureHall() {
		if(lecture != null)
			return lecture.getCurrentLectHallName();
		else
			return "No hall";
	}
	public double getGameTime() {
		return gameTime;
	}
	
	public void printMyName() { //prints my name
		System.out.println("Rowan Diepenbrock");
	}
	
	private void incTime(double frameTime) { //increases the game time by 1
		this.gameTime+=0.5/frameTime;
	}
	
	public double getFrameTime() {
		return frameTime;
	}
	//next frame with the framtime/elapsed time passed in from sacrun
	public void nextFrame(double frameTime) {
		if(playMode == true) { //if game is in play mode (isn't paused), run next frame
			this.frameTime = frameTime;
			if(gameOver == false) { //makes sure that you can't go the next frame if the game ended already
				incTime(frameTime);
				if(lecture.getLectureTime()==0) {
					lecture.assignHall("No Hall"); //set the hall name back to nothing if lecture has ended
					//probability to start and assign a lecture hall if lecture time is 0
					int rand = random.nextInt(150)+1;
					if((rand)==5) {
						System.out.println("Lecture has started");
						setMessage("Lecture has started.");
						lecture.lectureStart(40); //starts lecture and makes start variable true
					
						//assign the active lecture to a random lecture hall
						int randHallList = 1+random.nextInt(3);
						switch(randHallList) {
						case 1:
							lecture.assignHall(hall1.getHallName());
							hall1.setCurrentLecture(lecture);
							break;
						case 2:
							lecture.assignHall(hall2.getHallName()); 
							hall2.setCurrentLecture(lecture);
							break;
						case 3:
							lecture.assignHall(hall3.getHallName()); 
							hall3.setCurrentLecture(lecture);
							break;
						}	
					}
			
					//old collision that i made way back in A1
					/*for(GameObject obj: gameObjVec) { //this will check for collision with lecture hall, not needed for A1 according to professor in office hours
						if(obj instanceof StudentPlayer) {
							//check for student collision
							if(lecture.getReachedLectStatus()==true) { //if the student player reached the lecture, end lecture
								for(GameObject obj2: gameObjVec) {
									if(obj2 instanceof LectureHall) { //calls the lectureHall handle collision, which ends the lecture and prints text saying you collided with the lectureHall
										obj2.handleCollide((StudentPlayer)obj);
									}
								}
							}
						}
					}*/

				}
				else {
					if(lecture.getLectureTime() <= 0 && lecture.getStarted()){ //if the student didn't reach the lecture when the lecture time reaches 0, increase their absence time
						objElements = gameObjVec.getIterator();
						while(objElements.hasNext()) {
							GameObject obj = (GameObject)objElements.getNext();
							if(obj instanceof StudentPlayer) {
								((Student) obj).setAbsenceTime(((Student) obj).getAbsenceTime()+1);
								lecture.endLecture();	
							}	
						}
					}
					lecture.decTime(frameTime); //if lecture has already started, decrease lecture time, passing in frame time for correct value setting
					
				}
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					GameObject obj = (GameObject)objElements.getNext(); 
					//move all students
					if(obj instanceof Student) {
						((Student)obj).move(frameTime);
					}	
					//check if the game has ended due to some conditions
					if(obj instanceof StudentPlayer && (((StudentPlayer) obj).getAbsenceTime() > 20 || ((StudentPlayer) obj).getHydration() <= 0 || ((StudentPlayer) obj).getWaterIntake() > 150)/*some arbitrary values for the conditions*/) {
						//end game
						System.out.println("Game Over. Time: "+Math.round(gameTime)); //prints game over text and game time
						setMessage("Game Over. Time: "+Math.round(gameTime));
						gameOver = true; //sets the boolean variable gameOver to true so that you can't continue pressing f and doing stuff.
						if(((StudentPlayer) obj).getAbsenceTime() > 10) {
							Dialog.show("Game Over","Too many absences. Final Game time: "+Math.round(gameTime), "Confirm", null);
							Display.getInstance().exitApplication();
						}
						else if(((StudentPlayer) obj).getHydration() <= 0) {
							((StudentPlayer) obj).setHydration(0);
							Dialog.show("Game Over","Ran out of hydration. Final Game time: "+Math.round(gameTime), "Confirm", null);
							Display.getInstance().exitApplication();
						}
						else if(((StudentPlayer) obj).getWaterIntake() > 150) {
							Dialog.show("Game Over","Too much water intake. Final Game time: "+Math.round(gameTime), "Confirm", null);
							Display.getInstance().exitApplication();
						}
					}
				}
				//for collision, nested loop to check collision and then handle collide for every object
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					GameObject obj = (GameObject)objElements.getNext();
					IIterator objElements2 = gameObjVec.getIterator();
					while(objElements2.hasNext()) {
						GameObject obj2 = (GameObject)objElements2.getNext();
						if((obj2 instanceof Student) && (obj2!=obj)) { //if the collided object is a student
							if(collided(obj, obj2)) {
								obj.handleCollide((Student)obj2); //calls the handle collide of obj and passes in obj2 into it
							}
						}
						
					}
				}
			}
			//notify observers at end of method
			setChanged();
			notifyObservers();
		}
	}

	//collision checking method returning true if the AABB sides are past one another
	private boolean collided(GameObject obj, GameObject obj2) {
		double l1 = obj.getX()-obj.getSize()/2;
		double r1 = obj.getX()+obj.getSize()/2;
		double t1 = obj.getY()-obj.getSize()/2;
		double b1 = obj.getY()+obj.getSize()/2;
		double l2 = obj2.getX()-obj2.getSize()/2;
		double r2 = obj2.getX()+obj2.getSize()/2;
		double t2 = obj2.getY()-obj2.getSize()/2;
		double b2 = obj2.getY()+obj2.getSize()/2;
		if( (r1 < l2) || (r2 < l1) || (t2 > b1) || (t1 > b2)) {
			if(obj.collideVecContains(obj2)) { //if the objects aren't colliding and they have each other in their vectors, remove them from the vectors
				obj.removeFromCollideVec(obj2);
				obj2.removeFromCollideVec(obj);
			}
			return false;
		}
		else if(obj.collideVecContains(obj2)) { //previously collided, return false
			return false;
		}
		else { //not collided or in vectors, add to each other's vectors and return true
			obj.addToCollideVec(obj2);
			obj2.addToCollideVec(obj);
			return true;
		}
	}

	//method in gamemodel to call the setStrat method for the current instance of StudentWithStrategy
	public void changeStrat() {
		objElements = gameObjVec.getIterator();
		while(objElements.hasNext()) {
			GameObject obj = (GameObject)objElements.getNext(); 
			if(obj instanceof StudentWithStrategy) {
				((StudentWithStrategy) obj).setStrategy(); //changes strat based off random num input of 1-3
				((StudentWithStrategy) obj).setStratChanged(true);
			}
		}
		setMessage("Changed Strategies.");
		//notify observers at end of method
		setChanged();
		notifyObservers();
	}
	
	//command methods for command classes to call
	public void pauseCommand() {
		this.playMode = false; //change play mode to false (pause the game)
		this.pP = "Play"; //change the text for the button to play
		setChanged();
		notifyObservers();
	}
	public void playCommand() {
		this.playMode = true; //change the play mode back to true 
		this.pP = "Pause"; //change the text for the button to pause
		setChanged();
		notifyObservers();
	}
	public void changePositionCommand() {
		if(playMode == false) { //if game is paused
			objElements = gameObjVec.getIterator();
			while(objElements.hasNext()) {
				GameObject obj = (GameObject)objElements.getNext(); 
				if(obj.isSelected()) { //and obj is selected
					changePos = true; //set change pos to true
				}
			}
		}
	}
	public void aboutCommand() {
		//display dialog with about info
		Dialog.show("About:", "Rowan Diepenbrock, Spring 2026", "Confirm", null);
	}
	public void exitCommand() {
		//display dialog asking if you want to quit
		boolean quit = Dialog.show("Confirm Exit?", "Are you sure you want to exit?", "Yes", "No");
		if(quit == true) { //if quit is true, i.e. they pressed yes, exit app
			Display.getInstance().exitApplication();
		}
	}
	public void studentCommand() {
		//displays dialog with textbox command
		Command c = new Command("Confirm");
		Command cl = new Command ("Cancel");
		Command[] cmds = new Command[] {c,cl};
		TextField studentNumBox = new TextField();
		Command cc = Dialog.show("Enter a student number:", studentNumBox, cmds);
		//checks input from textbox and acts accordingly
		String input = studentNumBox.getText();
		if(cc == c) {
			//do student stuff
			switch(input) { //switch statement to call collision between player and selected student.
			case "0": //student angry
				
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					Object obj = objElements.getNext(); 
					if(obj instanceof StudentAngry) {
						//causes a collision between singleton student and selected student object from the specified student collection
						StudentPlayer.getPlayer().handleCollide((Student)obj);	
						setMessage("Student has collided with angry student.");
						break;
					}
				}
				break; 
			case "1": //student biking
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					Object obj = objElements.getNext(); 
					if(obj instanceof StudentBiking) {
						//causes a collision between singleton student and selected student object from the specified student collection
						StudentPlayer.getPlayer().handleCollide((Student)obj);	
						setMessage("Student has collided with student riding bike.");
						break;
					}
				}
				break;
			case "2": //student car
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					Object obj = objElements.getNext(); 
					if(obj instanceof StudentCar) {
						//causes a collision between singleton student and selected student object from the specified student collection
						StudentPlayer.getPlayer().handleCollide((Student)obj);	
						setMessage("Student has collided with student driving car.");
						break;
					}
				}
				break;
			case "3": //student confused
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					Object obj = objElements.getNext(); 
					if(obj instanceof StudentConfused) {
						//causes a collision between singleton student and selected student object from the specified student collection
						StudentPlayer.getPlayer().handleCollide((Student)obj);	
						setMessage("Student has collided with confused student.");
						break;
					}
				}
				break;
			case "4": //student friendly
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					Object obj = objElements.getNext(); 
					if(obj instanceof StudentFriendly) {
						//causes a collision between singleton student randomly selected student object from the specified student collection
						StudentPlayer.getPlayer().handleCollide((Student)obj);	
						setMessage("Student has collided with friendly student.");
						break;
					}
				}
				break;
			case "5": //student happy
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					Object obj = objElements.getNext(); 
					if(obj instanceof StudentHappy) {
						//causes a collision between singleton student and selected student object from the specified student collection
						StudentPlayer.getPlayer().handleCollide((Student)obj);	
						setMessage("Student has collided with happy student.");
						break;
					}
				}
				break;
			case "6": //student nonstop
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					Object obj = objElements.getNext(); 
					if(obj instanceof StudentNonstop) {
						//causes a collision between singleton student and selected student object from the specified student collection
						StudentPlayer.getPlayer().handleCollide((Student)obj);	
						setMessage("Student has collided with non-stop student.");
						break;
					}
				}
				break;
			case "7": //student sleeping
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					Object obj = objElements.getNext(); 
					if(obj instanceof StudentSleeping) {
						//causes a collision between singleton student and selected student object from the specified student collection
						StudentPlayer.getPlayer().handleCollide((Student)obj);	
						setMessage("Student has collided with sleeping student.");
						break;
					}
				}
				break;
			case "8": //student running
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					Object obj = objElements.getNext(); 
					if(obj instanceof StudentRunning) {
						//causes a collision between singleton student and selected student object from the specified student collection
						StudentPlayer.getPlayer().handleCollide((Student)obj);	
						setMessage("Student has collided with running student.");
						break;
					}
				}
				break;
			case "9": //student with strat
				objElements = gameObjVec.getIterator();
				while(objElements.hasNext()) {
					Object obj = objElements.getNext(); 
					if(obj instanceof StudentWithStrategy) {
						//causes a collision between singleton student and selected student object from the specified student collection
						StudentPlayer.getPlayer().handleCollide((Student)obj);	
						setMessage("Student has collided with student with a strategy.");
						break;
					}
				}
				break;
			default:
				setMessage("Invalid student selection, please enter a number of 0-9 for student command.");
			}
		}
		else {
			//do other
			studentNumBox.clear(); //clears the text box if cancel was pressed
		}
		//notify observers at end of method
		setChanged();
		notifyObservers();
	}
	
	/*
	//don't recommend calling this --> causes null pointer exception
	public Student randomStudent() { //gets a random student from the GameModel vector and returns it
		//int randomElement = random.nextInt(gameObjVec.size());
		objElements = gameObjVec.getIterator(); //technically not needed, but i'll keep it here just to be safe
		GameObject randomObj = (GameObject)objElements.randomElement();
		while((randomObj instanceof Facility) || (randomObj instanceof StudentPlayer)) {
			randomObj = (GameObject)objElements.randomElement();
		}
		System.out.println("Random Student: "+randomObj.getName());
		return (Student)randomObj;
	}
	//same goes for this
	public void randomStudentCollision(Student Player) { //causes a fake collision between the random student and the player
		Player.studentCollision(Player, randomStudent());
	} //dammit i was hoping this would work but noooo... wait, it actually works... all i had to do was cast to type student
	*/

	public void printObjInfo() { //prints out the game time, loops through the vecor of game objects and prints out their information
		System.out.println();
		System.out.println("Time: "+gameTime+" =========================");
		objElements = gameObjVec.getIterator();
		while(objElements.hasNext()) {
			GameObject obj = (GameObject)objElements.getNext();
			System.out.println(obj.toString());
		}
		System.out.println();
	}
	
	//used still by a few of the commands
	public void playerInput(char input) { //handles player input to call the player informations for A1
		objElements = gameObjVec.getIterator();
		while(objElements.hasNext()) {
			GameObject obj = (GameObject)objElements.getNext();
			if(obj instanceof StudentPlayer) {
				switch(input) {
					case 'a':
						if(getStopped()==false)
							((StudentPlayer) obj).turnLeft();
						break;
					case 'd':
						if(getStopped()==false)
							((StudentPlayer) obj).turnRight();
						break;
					case 's':
						if(getStopped()==false)
							((StudentPlayer) obj).stopMoving();
						break;
					case 'w':
						if(getStopped()==false)
							((StudentPlayer) obj).startMoving();
						break;
					case '1':
						pretendLectureHallCollide((StudentPlayer)obj);
						break;
					case '2':
						((StudentPlayer) obj).goToRestroom();
						setMessage("Student has collided with restroom, water intake reset");
						System.out.println("Player has collided with the restroom, water intake reset.");
						break;
					case '3':
						((StudentPlayer) obj).drinkWater();
						System.out.println("Player has collided with the water fountain and drank water. Hydration reset and water increased by the value change");
						setMessage("Student has collided with water dispenser. Hydration reset and water increased by the value change.");
						break;
					case '4':
						//randomStudentCollision((StudentPlayer)obj);
						break;
				}
			}
		}
		//notify observers at end of method
		setChanged();
		notifyObservers();
	}
	
	//few more getters and setters
	public int getWorldWidth() { //returns the width of the game
		return worldWidth;
	}
	public void setWorldWidth(int newWidth) { //sets the world width (the viewMap width)
		this.worldWidth = newWidth;
	}
	public int getWorldHeight() { //returns the height of the game
		return worldHeight;
	}
	public void setWorldHeight(int newHeight) { //sets the world height (the viewMap height)
		this.worldHeight = newHeight;
	}
	public boolean getPlayStatus() { //gets the status of playMode, i.e. if the game is paused or not (paused if false)
		return playMode;
	}

	
}
