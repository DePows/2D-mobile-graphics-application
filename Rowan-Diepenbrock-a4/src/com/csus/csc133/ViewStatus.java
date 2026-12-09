package com.csus.csc133;

import java.util.Observable;
import java.util.Observer;

import com.codename1.ui.Container;
import com.codename1.ui.Label;
import com.codename1.ui.layouts.BoxLayout;

public class ViewStatus extends Container implements Observer{ 	
	//fields
	private String lectureHall = "Alpine 204";
	private double lecTime = 0;
	private double gameTime = 0;
	private double absences = 0;
	private double hydration = 150;
	private double waterIntake = 0;
	private double timeRemain = 0;
	private Label label, lectNameLabel, lectTimeLabel, gameTimeLabel, absenceLabel, hydrationLabel, waterLabel, timeRLabel;
	
	
	//constructor
	public ViewStatus() {
		setLayout(new BoxLayout(BoxLayout.Y_AXIS)); //sets up vertical layout
		//adds labels to container
		add(label = new Label("Lecture Hall"));
		add(lectNameLabel = new Label(lectureHall));
		add(label = new Label("Lecture Time Remaining"));
		add(lectTimeLabel = new Label(lecTime+""));
		add(label = new Label("Game Time"));
		add(gameTimeLabel = new Label(gameTime+""));
		add(label = new Label("Absences"));
		add(absenceLabel = new Label(absences+""));
		add(label = new Label("Hydration"));
		add(hydrationLabel = new Label(hydration+""));
		add(label = new Label("Water Intake"));
		add(waterLabel = new Label(waterIntake+""));
		add(label = new Label("Hold"));
		add(timeRLabel = new Label(timeRemain+""));
	}

	//methods
	@Override
	public void update(Observable o, Object data) {
		//reassigns values to up to date ones from GameModel
		this.lecTime = Math.round(((GameModel)o).getLectureTime());
		this.lectureHall = ((GameModel)o).getLectureHall();
		this.gameTime = Math.round(((GameModel)o).getGameTime());
		GameObjectCollection g = ((GameModel)o).getGameObjCollection();
		IIterator i = g.getIterator();
		while(i.hasNext()) {
			GameObject obj = (GameObject)i.getNext();
			if(obj instanceof StudentPlayer) {
				this.absences = ((Student) obj).getAbsenceTime();
				this.hydration = Math.round(((Student) obj).getHydration());
				this.waterIntake = Math.round(((Student) obj).getWaterIntake());
				this.timeRemain = Math.round(((Student) obj).getTimeRemain());
			}
		}
		//reassigns labels' text
		this.lectNameLabel.setText(lectureHall);
		this.lectTimeLabel.setText(lecTime+"");
		this.gameTimeLabel.setText(gameTime+"");
		this.absenceLabel.setText(absences+"");
		this.hydrationLabel.setText(hydration+"");
		this.waterLabel.setText(waterIntake+"");
		this.timeRLabel.setText(timeRemain+"");
		revalidate(); //makes sure text is legible
	}
	
	
}
