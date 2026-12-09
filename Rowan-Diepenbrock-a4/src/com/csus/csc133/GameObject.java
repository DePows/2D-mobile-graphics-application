package com.csus.csc133;

import java.lang.Math;
import java.util.Random;

import com.codename1.charts.util.ColorUtil;
import com.codename1.ui.Graphics;
import com.codename1.ui.Transform;
import com.codename1.ui.Transform.NotInvertibleException;

public abstract class GameObject implements ISelectable{
	//fields
	//private Student s;
	private String name;
	private Random random = new Random();
	private int color;
	private int size;
	private boolean selected;
	private GameObjectCollection collideVec = new GameObjectCollection();
	//private IIterator i;
	private Transform translateForm;
	private Transform rotateForm; 
	private Transform drawXform;
	private int[] pX, pY;
	
	public GameObject() {
		color = ColorUtil.rgb(255, 0, 0); //sets default game object color to red
		selected = false;
		//i = collideVec.getIterator();
		translateForm = Transform.makeIdentity();
		rotateForm = Transform.makeIdentity();
		drawXform = Transform.makeIdentity();
		
	}
	
	//methods
	public void rotate(double angle) {
		this.rotateForm = Transform.makeRotation((float)Math.toRadians(angle), 0, 0);
	}
	@Override
	public void setSelected(boolean b) { //set selected boolean var
		this.selected = b;
	}
	@Override
	public boolean isSelected() { //returns boolean var for selection
		return selected;
	}
	@Override
	public boolean contains(int x, int y) { //checks if the object contains the x and y of the pointer. Works pretty much the same as the collided method in gamemodel
		double l1 = getX()-getSize()/2;
		double r1 = getX()+getSize()/2;
		double t1 = getY()-getSize()/2;
		double b1 = getY()+getSize()/2;
		if( (r1 < x) || (x < l1) || (y > b1) || (t1 > y)) {
			return false;
		}
		else {
			return true;
		}
	}
	public boolean contain(float[] pt, int pAbsX, int pAbsY) { //new contain method that gets the inverse and then sees if its in the local area of the object
		try{ 
			float[] ptInv = {0,0};
			Transform inverse = Transform.makeIdentity();
			drawXform.getInverse(inverse);
			inverse.transformPoint(pt,ptInv);
			ptInv[0] -= pAbsX; ptInv[1] -= pAbsY;
		//if(this instanceof StudentPlayer) {
			//System.out.println(drawXform);
			//System.out.println(ptInv[0] + " , " + ptInv[1]);
		//}
			return Math.abs(ptInv[0]) < size / 2.0f && Math.abs(ptInv[1]) < size / 2.0f; //(ptInv[0]*ptInv[0] + ptInv[1]*ptInv[1] < size * size);
		}catch(NotInvertibleException e) {
			e.getStackTrace();}
		return false;
		
		/*boolean hit = false;
		try {
			float[] pts = {x, y};
			Transform inverseConcatLTs = Transform.makeIdentity();
			Transform xForm = Transform.makeTranslation(absX, absY);
			//xForm.concatenate(localXform);
			xForm.translate(-absX, -absY);
			xForm.getInverse(drawXform);
			inverseConcatLTs.transformPoint(pts, pts);
			GameObjectCollection vec = GameModel.getGameModel().getGameObjCollection();
			IIterator iterator = vec.getIterator();
			while(iterator.hasNext()) {
				GameObject obj = (GameObject)iterator.getNext();
				hit |= obj.contain(pts[0],pts[1],absX, absY);
			}
			hit |= selfHit(pts[0],pts[1]);
		} catch (NotInvertibleException e) { }
		return hit;*/
		//double absX = getX();
		//double absY = getY();
	}
	
	/*public boolean selfHit(float x, float y) {
		return false; //default never hit
	}*/
	public float[] getInverse(float x, float y) { //gets the inverse of an object
		float[] pts = {x, y};
		Transform inverseConcatLTs = Transform.makeIdentity();
		try {
			drawXform.getInverse(inverseConcatLTs);
		} catch (NotInvertibleException e) {
			e.printStackTrace();
		}
		inverseConcatLTs.transformPoint(pts, pts);
		return pts;
	}
	public void setDrawXForm(Graphics g) { //passes in the graphics object from draw to get the transform and set it to drawXform
		g.getTransform(drawXform);
	}
	
	//collide vector access for each object
	public void addToCollideVec(Object obj) { //add to vector
		this.collideVec.add(obj);
	}
	public void removeFromCollideVec(Object obj) { //remove from vector
		this.collideVec.remove(obj);
	}
	public boolean collideVecContains(Object obj) { //see if vector contains an object
		return collideVec.contains(obj);
	}
	public abstract void handleCollide(Student s); //abstract method to handle collision. To be overwritten by certain classes.

	public abstract void draw(Graphics g, int x, int y); //abstract method for each object/type of object to override and do differently
	
	public void setColor(int newColor) { //sets object color
		this.color = newColor;
	}
	public int getColor() { //gets object color
		return color;
	}
	public int[] getPX() {
		return pX;
	}
	public void setPX(int x, int x1, int x2){
		this.pX = new int[] {x, x1, x2};
	}
	public int[] getPY() {
		return pY;
	}
	public void setPY(int y, int y1, int y2) {
		this.pY = new int[] {y, y1, y2};
	}
	public void setSize(int newSize) { //sets object size
		this.size = newSize;
	}
	public int getSize() { //gets object size
		return size;
	}
	public Transform getTranslateForm() {
		return translateForm;
	}
	public Transform getRotateForm() {
		return rotateForm;
	}
	public Transform getDrawXForm() {
		return drawXform;
	}
	public void randomCord(int width, int height) { //sets a random position. To be called at game initialization
		float posX2 = (float)random.nextInt(width)+1;
		float posY2 = (float)random.nextInt(height)+1;
		//if(this instanceof Facility)
			//posY2 = 0;
		translateForm = Transform.makeTranslation(posX2, posY2);
		//System.out.println(this + "," + posX2 + " , " + posY2);
	}
	
	public String getName() { //returns the class name which is set in each classes constructor
		return name;
	}
	
	public void setName(String newName) { //sets the class name to be retrieved for printing
		this.name = newName;
	}
	
	public double getX() { //gets the x position of an object
		return translateForm.getTranslateX();
	}
	
	public double getY() { //gets the y position of an object
		return translateForm.getTranslateY();
	}
	
	public void setX(double newX) { //sets the x position of an object
		translateForm = Transform.makeTranslation((float)newX, (float)getY());
	}
	
	public void setY(double newY) { //sets the y position of an object
		translateForm = Transform.makeTranslation((float)getX(), (float)newY);
	}
	
	public String toString() { //overwrites the default toString with the required info for printing
		return name+", pos ("+Math.round(getX()*10.0)/10.0+","+Math.round(getY()*10.0)/10.0+")";
	}
}
