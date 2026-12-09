package com.csus.csc133;

public class RandomStrat implements IStrategy{
	private Student s;
	
	public RandomStrat(Student s) {
		this.s = s;
	}
	
	@Override
	public void apply() { //sets head of student with strat to the random via student method
		s.randomHead();
		// TODO Auto-generated method stub
		/*GameObjectCollection g = GameModel.getGameModel().getGameObjCollection();
		IIterator i = g.getIterator();
		while(i.hasNext()){
			GameObject obj = (GameObject)i.getNext();
			if(obj instanceof StudentWithStrategy) {
				((StudentWithStrategy) obj).randomHead(); //applies the same randomHead method from confused student to the randomStrat
				continue;
			}
		} */
	}

}
