package com.csus.csc133;

import com.codename1.ui.Command;
import com.codename1.ui.events.ActionEvent;

public class PlayerCommands extends Command{
	//fields
	private String command;
	
	//constructor
	public PlayerCommands(String command) {
		super(command);
	}
	
	//methods
	@Override
	public void actionPerformed(ActionEvent ev) { //switch for what command in GameModel to be called based on the actionEvent
		switch(getCommandName()) {
		case "Move":
			GameModel.getGameModel().playerInput('w');
			break;
		case "Stop":
			GameModel.getGameModel().playerInput('s');
			break;
		case "Turn Left":
			GameModel.getGameModel().playerInput('a');
			break;
		case "Turn Right":
			GameModel.getGameModel().playerInput('d');
			break;
		case "Lecture Hall":
			GameModel.getGameModel().playerInput('1');
			break;
		case "Restroom":
			GameModel.getGameModel().playerInput('2');
			break;
		case "WaterDispenser":
			GameModel.getGameModel().playerInput('3');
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
