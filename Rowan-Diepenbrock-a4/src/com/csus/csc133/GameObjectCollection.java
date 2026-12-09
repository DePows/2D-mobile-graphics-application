package com.csus.csc133;

//import java.util.Random; 
import java.util.Vector;

public class GameObjectCollection implements ICollection{
	//fields
	private Vector<Object> objCollection;
	//private Random random;
	
	//constructor
	public GameObjectCollection() {
		objCollection = new Vector<Object>();
	}
	//methods
	@Override
	public void add(Object newObject) { //adds object
		objCollection.add(newObject);
	}
	@Override
	public void remove(Object object) { //removes specified object
		objCollection.remove(object);
	}
	
	@Override
	public IIterator getIterator() {
		return new GameObjectIterator();
	}
	@Override
	public int getSize() { //returns collection size
		return objCollection.size();
	}
	@Override
	public boolean contains(Object object) { //checks if the collection contains object
		if(objCollection.contains(object)) {
			return true;
		}
		else {
			return false;
		}
	}
	
	//private inner class
	private class GameObjectIterator implements IIterator {
		//fields
		private int currElementIndex;
		//constructor
		public GameObjectIterator() {
			currElementIndex = -1;
		}
		@Override
		public boolean hasNext() { //returns true if there are more elements in the collection, false if otherwise
			if(objCollection.size() <= 0) {
				return false;
			}
			if(currElementIndex == objCollection.size()-1) {
				return false;
			}
			return true;
		}
		@Override
		public Object getNext() { //returns the next available object from collection
			currElementIndex++;
			return (objCollection.elementAt(currElementIndex));
		}
		/*@Override
		public Object randomElement() {
			currElementIndex = random.nextInt(objCollection.size());
			return (objCollection.elementAt(currElementIndex));
		}*/
	}

}
