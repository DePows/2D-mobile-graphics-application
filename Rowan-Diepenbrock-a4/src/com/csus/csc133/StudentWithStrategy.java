package com.csus.csc133;

import java.util.Random;


public class StudentWithStrategy extends Student{
	//fields
	private IStrategy currStrategy;
	private String strategyName;
	private boolean stratChanged;
	
	//constructor
	public StudentWithStrategy() {
		setName("StudentWithStrategy");
		setStrategy();
		stratChanged = true;
	}

	//methods
	public void setStrategy() { //method to set the current strat
		Random r = new Random();
		int x = r.nextInt(3)+1;
		switch(x) { //sets random strat based off a random number
		case 1:
			currStrategy = new RandomStrat(this);
			System.out.println("Switched strat to random.");
			this.strategyName = "Random";
			//GameModel.getGameModel().setMessage("Switched strat to random.");
			break;
		case 2:
			currStrategy = new VerticalStrat(this);
			System.out.println("Switched strat to vertical.");
			this.strategyName = "Vertical";
			//GameModel.getGameModel().setMessage("Switched strat to vertical.");
			break;
		case 3:
			currStrategy = new HorizontalStrat(this);
			System.out.println("Switched strat to horizontal.");
			this.strategyName = "Horizontal";
			//GameModel.getGameModel().setMessage("Switched strat to horizontal.");
			break;
		}
	}
	//overwrites the parent toString to be parent toString + special info
	public String toString() {
		return super.toString()+", Current strategy: "+strategyName;
	}
	
	public void move(double elapsedTime) { //applies the current strat before moving the student
		//elapsedTime = GameModel.getGameModel().getFrameTime();
		if(stratChanged) {
			currStrategy.apply();
			stratChanged = false;
		}
		super.move(elapsedTime);
		
	}
	public void setStratChanged(boolean b) {
		this.stratChanged = b;
	}
	/*@Override
	public void draw(Graphics g, int x, int y) {
		super.draw(g, x, y);
		g.drawString(getName(), (int)getX()+x-50, (int)getY()+y+50);
	}*/
	@Override
	public void handleCollide(Student s) {
		// TODO Auto-generated method stub
		super.handleCollide(s);
		if(s instanceof StudentPlayer)
			GameModel.getGameModel().setMessage("Student has collided with student with a strategy.");
	}

}
