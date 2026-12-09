package com.csus.csc133;

import java.util.Random;

public class HorizontalStrat implements IStrategy{
	private Student s;
	
	public HorizontalStrat(Student s) {
		this.s = s;
	}
	@Override
	public void apply() {
		Random r = new Random();
		if(r.nextInt(2)==0) { //since this is the horizontal strat, the student either goes left or right,
			s.setHead(90);	  //so the head is randomly set to one of the two horizontal directions at the apply call
		}
		else {
			s.setHead(270);
		}
		/*// TODO Auto-generated method stub
		GameObjectCollection g = GameModel.getGameModel().getGameObjCollection();
		IIterator i = g.getIterator();
		while(i.hasNext()){
			GameObject obj = (GameObject)i.getNext();
			if(obj instanceof StudentWithStrategy) {
				Random r = new Random();
				if(r.nextInt(2)==0) { //since this is the horizontal strat, the student either goes left or right,
					((StudentWithStrategy) obj).setHead(0);		       //so the head is randomly set to one of the two horizontal directions at the apply call
					continue;
				}
				else {
					((StudentWithStrategy) obj).setHead(180);
					continue;
				}
			}
		}*/
	}

}
