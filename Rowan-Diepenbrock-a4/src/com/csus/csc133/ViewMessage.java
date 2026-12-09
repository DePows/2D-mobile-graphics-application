package com.csus.csc133;

import java.util.Observable;
import java.util.Observer;

import com.codename1.charts.util.ColorUtil;
import com.codename1.ui.Container;
import com.codename1.ui.Label;
import com.codename1.ui.plaf.Border;

public class ViewMessage extends Container implements Observer{
	//fields
	private Label messageLabel;
	private String message = "Game Start!";
	
	//constructor
	public ViewMessage() {
		getStyle().setBorder(Border.createLineBorder(3, ColorUtil.BLACK)); //sets border style
		add(messageLabel = new Label(message)); //adds message label to container
	}

	//methods
	@Override
	public void update(Observable o, Object data) { //update method from interface
		// TODO Auto-generated method stub
		this.message = ((GameModel)o).getMessage(); //reassigns message value
		this.messageLabel.setText(message); //reassigns the label's text
		revalidate(); //makes sure text is not cut off
	}
	
}
