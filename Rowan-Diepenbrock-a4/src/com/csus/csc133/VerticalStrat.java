package com.csus.csc133;

import java.util.Random;

public class VerticalStrat implements IStrategy{
	//fields
	private Student s;
	
	//constructor
	public VerticalStrat(Student s) {
		this.s = s;
	}
	@Override
	public void apply() { //interface method that is overridden
		Random random = new Random();
		if(random.nextInt(2)==0) { //since this is the vertical strat, the student either goes up or down,
			s.setHead(0);		   //so the head is randomly set to one of the two vertical directions at the apply call	
			//i had this as 90 and 270 before, but in testing it seemed like it was going horizontally, so i swapped the horizontal and vertical values and ig it works?
		}
		else {
			s.setHead(180);
		}
		
		//some old bad code
		/*
		GameObjectCollection g = GameModel.getGameModel().getGameObjCollection();
		IIterator i = g.getIterator();
		while(i.hasNext()){
			GameObject obj = (GameObject)i.getNext();
			if(obj instanceof StudentWithStrategy) {
				Random random = new Random();
				if(random.nextInt(2)==0) { //since this is the vertical strat, the student either goes up or down,
					((StudentWithStrategy) obj).setHead(90);		   //so the head is randomly set to one of the two vertical directions at the apply call
					continue;
				}
				else {
					((StudentWithStrategy) obj).setHead(270);
					continue;
				}
			}
		}*/
		
	}

}
