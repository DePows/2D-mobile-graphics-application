package com.csus.csc133;

import java.util.Observable;
import java.util.Observer;

import com.codename1.ui.Button;
import com.codename1.ui.Container;
//import com.codename1.ui.Label;
import com.codename1.ui.layouts.BoxLayout;

public class ViewButtons extends Container implements Observer{
	//fields
	private Button cs, lh, r, wd, st, p, chp;
	private ButtonCommands pause = new ButtonCommands("Pause");
	private ButtonCommands play = new ButtonCommands("Play");
	private String pP;
	
	//private Label pause;
	
	//constructor
	public ViewButtons() {
		//basically just pulled my code from what i had in sacrun, just now it's in its own container class
		pP ="Pause";
		setLayout(new BoxLayout(BoxLayout.Y_AXIS)); //sets layout
		//init buttons
		Button m = new WestButtons("Move"); //i added my movement buttons back
		Button s = new WestButtons("Stop");
		Button tl = new WestButtons("Turn Left");
		Button tr = new WestButtons("Turn Right");
		cs = new WestButtons("Change Strategies");
		//lh = new WestButtons("Lecture Hall");
		//r = new WestButtons("Restroom");
		//wd = new WestButtons("WaterDispenser");
		//st = new WestButtons("Student");
		p = new WestButtons(pP);
		chp = new WestButtons("Change Position");
		
		//Button nf = new WestButtons("NextFrame");
		//assign commands to buttons
		m.setCommand(new PlayerCommands("Move"));
		s.setCommand(new PlayerCommands("Stop"));
		tl.setCommand(new PlayerCommands("Turn Left"));
		tr.setCommand(new PlayerCommands("Turn Right"));
		cs.setCommand(new ButtonCommands("Change Strategies"));
		//lh.setCommand(new PlayerCommands("Lecture Hall"));
		//r.setCommand(new PlayerCommands("Restroom"));
		//wd.setCommand(new PlayerCommands("WaterDispenser"));
		//st.setCommand(new ButtonCommands("Student"));
		p.setCommand(pause);
		chp.setCommand(new ButtonCommands("Change Position"));
		//nf.setCommand(new ButtonCommands("NextFrame"));
		//add buttons
		add(m).add(s).add(tl).add(tr).add(cs)/*.add(lh).add(r).add(wd).add(st)*/.add(p).add(chp);//.add(nf);
		revalidate(); //makes sure that displayed info isn't cut off
	}
	
	//update method
	@Override
	public void update(Observable observable, Object data) { //on update, change the label and command for the change pos button
		// TODO Auto-generated method stub
		this.pP = GameModel.getGameModel().getPPButtonTxt();
		if(((GameModel)observable).getPlayStatus()==false){
			this.p.setText(pP);
			this.p.setCommand(play);
		}
		else {
			this.p.setText(pP);
			this.p.setCommand(pause);
		}
		revalidate();
	}

}
