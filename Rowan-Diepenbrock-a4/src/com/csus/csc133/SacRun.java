package com.csus.csc133;

import com.codename1.ui.*;  
import com.codename1.ui.layouts.BorderLayout;
//import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.util.UITimer;

public class SacRun extends Form implements Runnable{
	
	private GameModel gm;
	private int frameTime = 20;
	private ViewMap center;
	
	public SacRun(){
		gm = GameModel.getGameModel();
		//vs = new ViewStatus();
		//vMessage = new ViewMessage();
		//vMap = new ViewMap();
		
		//A1();
		A2();
			
		gm.init();
		
		//timer for animation
		UITimer timer = new UITimer(this);
		timer.schedule(frameTime, true, this);
		
		center.init();
	}
	/*
	//UI provided for A1 only, remove it in A2
	private void A1() {
		Label myLabel=new Label("Enter a Command:");
		TextField myTextField=new TextField();
		this.add(myLabel).add(myTextField);
		this.show();
		myTextField.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent evt) {
				String sCommand=myTextField.getText().toString();
				myTextField.clear();
				if(sCommand.isEmpty()) return;
				handleInput(sCommand.charAt(0));
			}
		});
	}
	*/

	//overwritten run method from interface for animation
	@Override
	public void run() {
		// TODO Auto-generated method stub
		gm.nextFrame(frameTime);
	}
	
	//A2 method for second assignment
	private void A2() {
		//sets up layout and adds the different containers to their areas
		setLayout(new BorderLayout());
		ViewMessage south = new ViewMessage();
		center = new ViewMap();
		ViewStatus east = new ViewStatus();
		ViewButtons west = new ViewButtons();
		add(BorderLayout.SOUTH, south);
		add(BorderLayout.CENTER, center);
		add(BorderLayout.EAST, east);
		setToolBar();
		add(BorderLayout.WEST, west);
		revalidate();
		
		//adds observers to gamemodel
		gm.addObserver(south);
		gm.addObserver(center);
		gm.addObserver(east);
		gm.addObserver(west);
		
		this.show(); //shows display
		//sets height for gamemodel to the height and width of the center container
		gm.setWorldHeight(center.getHeight());
		gm.setWorldWidth(center.getWidth());
		
	}
	private void setToolBar() { //toolbar container method
		Toolbar toolbar = new Toolbar();
		setToolbar(toolbar); //init toolbar
		//create toolbar commands
		Command changeStrategies = new ButtonCommands("Change Strategies");
		Command about = new ButtonCommands("About");
		Command exit = new ButtonCommands("Exit");
		//Command lectureHall = new PlayerCommands("Lecture Hall");
		//add commands to toolbar
		toolbar.addCommandToLeftSideMenu(changeStrategies);
		toolbar.addCommandToLeftSideMenu(about);
		toolbar.addCommandToLeftSideMenu(exit);
		//toolbar.addCommandToRightBar(lectureHall);
		toolbar.addCommandToRightBar(about);
		revalidate();
	}
	//no longer needed --> made a separate class for it
	/*private void buttonContainer() { //button container method for the west part of the app
		Container c = new Container();
		c.setLayout(new BoxLayout(BoxLayout.Y_AXIS)); //sets layout
		//init buttons
		//Button m = new WestButtons("Move");
		//Button s = new WestButtons("Stop");
		//Button tl = new WestButtons("Turn Left");
		//Button tr = new WestButtons("Turn Right");
		Button cs = new WestButtons("Change Strategies");
		Button lh = new WestButtons("Lecture Hall");
		Button r = new WestButtons("Restroom");
		Button wd = new WestButtons("WaterDispenser");
		Button st = new WestButtons("Student");
		this.p = new WestButtons("Pause");
		Button chp = new WestButtons("Change Position");
		
		//Button nf = new WestButtons("NextFrame");
		//assign commands to buttons
		//m.setCommand(new PlayerCommands("Move"));
		//s.setCommand(new PlayerCommands("Stop"));
		//tl.setCommand(new PlayerCommands("Turn Left"));
		//tr.setCommand(new PlayerCommands("Turn Right"));
		cs.setCommand(new ButtonCommands("Change Strategies"));
		lh.setCommand(new PlayerCommands("Lecture Hall"));
		r.setCommand(new PlayerCommands("Restroom"));
		wd.setCommand(new PlayerCommands("WaterDispenser"));
		st.setCommand(new ButtonCommands("Student"));
		p.setCommand(new ButtonCommands("Pause"));
		chp.setCommand(new ButtonCommands("Change Position"));
		//nf.setCommand(new ButtonCommands("NextFrame"));
		//add buttons
		/*c.add(m).add(s).add(tl).add(tr)c.add(cs).add(lh).add(r).add(wd).add(st).add(p).add(chp);//.add(nf);
		add(BorderLayout.WEST, c);
		revalidate(); //makes sure that displayed info isn't cut off
		
		gm.setButtonWidth(c.getWidth());
	}*/
	
	//wasd keyboard input handling for player movement
	@Override
	public void keyPressed(int keyCode) {
		if(gm.getStopped()==false) { //if the player has collided and is stopped/has a hold, don't allow input change
			switch(keyCode) {
			case 'w':
				gm.playerInput('w');
				break;
			case 'a':
				gm.playerInput('a');
				break;
			case 's':
				gm.playerInput('s');
				break;
			case 'd':
				gm.playerInput('d');
				break;	
			/*case '1': //VTM testing case
				center.debug(); */
			}
		}
		center.updateVTM();
	}
	
	/*
	private void handleInput(char key) {
		//TODO: add code to handle different key command
		switch(key) {
			case 'w':
				//ask StudentPlayer to move (shouldn't change pos)
				//gm.playerInput(key);
				break;
			case 's':
				//ask StudentPlayer to stop moving
				//gm.playerInput(key);
				break;
			case 'a':
				//ask StudentPlayer to turn left
				//gm.playerInput(key);
				break;
			case 'd':
				//ask StudentPlayer to turn right
				//gm.playerInput(key);
				break;
			case '1':
				//Pretend there is collision between StudentPlayer and LectureHall
				//gm.playerInput(key);//doesn't actually check for collision, but does call the LectureHall handleCollsion method
				break;
			case '2':
				//Pretend there is collision between StudentPlayer and Restroom
				//gm.playerInput(key); //since we aren't checking for collision we can just call the method to go to the restroom
				break;
			case '3':
				//Pretend there is collision between StudentPlayer and WaterDispenser
				//gm.playerInput(key); //since we aren't checking for collision we can just call the method for drinking water
				break;
			case '4':
				//randomly pick a non-player Student instance in the GameModel, and then pretend there is
				//collision between StudentPlayer and this selected Student
				gm.playerInput(key);
				break;
			case 'f':
				//tell GameModel to go to next frame
				//gm.nextFrame(); 
				break;
			case 'm':
				//output game info to console
				gm.printObjInfo();
				break;
			case 'n':
				//output name to console
				gm.printMyName();
				break;
			default:
				break;
		}
		
	}*/
		
}
