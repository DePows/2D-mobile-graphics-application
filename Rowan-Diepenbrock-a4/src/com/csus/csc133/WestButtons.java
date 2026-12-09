package com.csus.csc133;

import com.codename1.charts.util.ColorUtil;
import com.codename1.ui.Button;
import com.codename1.ui.plaf.Border;

public class WestButtons extends Button{ //OO encapsulation subclass for styling buttons
	//constructor
	public WestButtons(String buttonText) {
		super(buttonText);
		//sets general style of buttons
		getStyle().setBorder(Border.createLineBorder(3, ColorUtil.BLACK));
		getStyle().setBgTransparency(255);
		getStyle().setBgColor(ColorUtil.rgb(0,0,155));
		getStyle().setFgColor(ColorUtil.WHITE);
	}
}
