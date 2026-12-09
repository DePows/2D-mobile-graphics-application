package com.csus.csc133;

import java.util.Observable;
import java.util.Observer;

import com.codename1.charts.util.ColorUtil;
import com.codename1.ui.Container;
import com.codename1.ui.Graphics;
import com.codename1.ui.Transform;
import com.codename1.ui.Transform.NotInvertibleException;
import com.codename1.ui.plaf.Border;

public class ViewMap extends Container implements Observer{
	//fields
	//private int size = 0;
	private int screenWidth;
	private int screenHeight;
	private int viewL = 0;
	private int viewB = 0;
	private int viewWidth = getWidth();
	private int viewHeight = getHeight();
	
	private int pPrevDragLocX, pPrevDragLocY = -1;
	private boolean isPinch = false;
	private boolean isDragged = false;
	
	private int originalViewWidth;
	private int originalViewHeight;
	
	Transform VTM, W2ND, ND2D;
	
	//constructor
	public ViewMap() {
		//sets the border style of the container
		getStyle().setBorder(Border.createLineBorder(3, ColorUtil.rgb(255,0,0)));
		
	}

	//methods
	public void init() { //init method for VTM
		//setupWorld();
		originalViewWidth = viewWidth = screenWidth = this.getWidth();
		originalViewHeight = viewHeight = screenHeight = this.getHeight();
		updateVTM();
	}
	
	public void updateVTM() { //update VTM method
		VTM = Transform.makeIdentity();
		W2ND = Transform.makeScale(100.0f/viewWidth, 100.0f/viewHeight);
		W2ND.translate(-viewL, -viewB);
		ND2D = Transform.makeTranslation(0.0f, screenHeight);
		ND2D.scale(screenWidth/100.0f, -screenHeight/100.0f);
		VTM.concatenate(ND2D);
		VTM.concatenate(W2ND);
	}
	/*public void setupWorld() {
		
	}*/
	
	@Override
	public void update(Observable observable, Object data) {
		// TODO Auto-generated method stub
		if(observable instanceof GameModel) {
			//((GameModel)observable).printObjInfo(); //prints A1 'm' command to console when notified. Mostly just for testing.
			repaint();
			revalidate();
		}
	}
	public void zoom(float factor) { //zoom method
		float newWidth = viewWidth * factor;
		float newHeight = viewHeight * factor;
		if(newWidth<400 || newHeight<200 || newWidth>5000 || newHeight>2500)
			return;
		viewL += (viewWidth - newWidth)/2;
		viewB += (viewHeight - newHeight)/2;
		viewWidth = (int)newWidth;
		viewHeight = (int)newHeight;
		this.repaint();
	}
	public void panHorizontal(double delta) { //pan horizontally
		viewL += delta;
		this.repaint();
	}
	public void panVertical(double delta) { //pan vertically
		viewB += delta;
		this.repaint();
	}
	@Override
	public boolean pinch(float scale) { //method for pinch movement
		isPinch = true;
		super.pinch(scale);
		zoom(scale);
		return true;
	}
	@Override
	public void pointerPressed(int x, int y) { //altered pointer pressed for new functionality
		pPrevDragLocX = x;
		pPrevDragLocY = y;
		
		//x = x - getParent().getAbsoluteX() - getX();
		//y = y - getParent().getAbsoluteY() - getY();
		//GameModel.getGameModel().pointerPressed(x,y);
		//System.out.println("x: "+x+" y: "+y);
	}
	@Override
	public void pointerDragged(int x, int y) { //pointer method for dragging mouse
		isDragged = true;
		double dx = pPrevDragLocX - x;
		double dy = pPrevDragLocY - y;
		dx *= (viewWidth/(float)screenWidth);
		dy *= -(viewHeight/(float)screenHeight);
		panHorizontal(dx);
		panVertical(dy);
		pPrevDragLocX = x;
		pPrevDragLocY = y;
	}
	@Override
	public void pointerReleased(int x, int y) { //new pointer method that calls the modified pointerPressed method in gamemodel
		if(isPinch || isDragged) {
			isDragged = false;
			isPinch = false;
			return;
		}
		float[] pt = {x,y};
		int absX = getParent().getAbsoluteX();
		int absY = getParent().getAbsoluteY();
		GameModel.getGameModel().pointerPressed(pt, absX, absY);
		repaint();
		/*Transform inverseConcatLTs = Transform.makeIdentity();
		try {
			float[] pts = {x,y};
			VTM.getInverse(inverseConcatLTs);
			inverseConcatLTs.transformPoint(pts, pts);
			
		}catch(NotInvertibleException e) {
			
		}
		*/
	}
	
	@Override
	public void paint(Graphics g) {
		super.paint(g);
		
		//getX() and getY() for the viewMap
		Transform xForm = Transform.makeTranslation(getX(), getY());
		
		//VTM
		updateVTM();
		xForm.concatenate(VTM);
		g.setColor(ColorUtil.BLACK);
		
		//Draw objects
		g.setTransform(xForm);
		g.drawRect(0, 0, screenWidth, screenHeight);
		GameObjectCollection collec = GameModel.getGameModel().getGameObjCollection();
		IIterator i = collec.getIterator();
		while(i.hasNext()) {
			GameObject obj = (GameObject)i.getNext();
			obj.draw(g, getParent().getAbsoluteX(), getParent().getAbsoluteY());
			//
			//obj.rotate((int)((Student) obj).getHead());
		}
		
		//Reset
		g.resetAffine();
	}

	//was here for testing the VTM by zooming in or out with a button
	/*public void debug() {
		// TODO Auto-generated method stub
		viewWidth = viewWidth/2;
		viewHeight = viewHeight/2;
	}*/
}
