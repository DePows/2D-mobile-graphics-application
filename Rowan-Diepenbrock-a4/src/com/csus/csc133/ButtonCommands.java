package com.csus.csc133;

import com.codename1.ui.Command;
import com.codename1.ui.events.ActionEvent;

public class ButtonCommands extends Command{
	//fields
	private String command;
	
	//constructor
	public ButtonCommands(String command) {
		super(command);
	}
	
	//methods
	@Override
	public void actionPerformed(ActionEvent ev){ //switch for what command in GameModel to be called based on the actionEvent
		switch(getCommandName()) {
		case "Student": 
			GameModel.getGameModel().studentCommand();
			break;
		/*case "NextFrame":
			GameModel.getGameModel().nextFrame();
			break;*/
		case "Change Strategies":
			GameModel.getGameModel().changeStrat();
			break;
		case "About":
			//display dialog with about info
			GameModel.getGameModel().aboutCommand();
			break;
		case "Exit":
			//display dialog asking if you want to quit
			GameModel.getGameModel().exitCommand();	
			break;
		case "Pause":
			GameModel.getGameModel().pauseCommand();
			break;
		case "Play":
			GameModel.getGameModel().playCommand();
			break;
		case "Change Position":
			GameModel.getGameModel().changePositionCommand();
			break;
		}
	}
	
	//getter and setter
	public void setCommandName(String commandName) {
		this.command = commandName;
	}
	public String getCommand() {
		return command;
	}

}
