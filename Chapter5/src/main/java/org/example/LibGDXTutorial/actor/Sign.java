package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class Sign extends BaseActor {
	// the text to be displayed
	private String text;
	// used to determine if sign text is currently being displayed
	private boolean isViewing;

	public Sign(float x, float y, Stage s) {
		super(x, y, s);
		loadTexture("assets/sign.png");
		text = " ";
		isViewing = false;
	}

	public void setText(String t) {
		text = t;
	}

	public String getText() {
		return text;
	}

	public void setViewing(boolean v) {
		isViewing = v;
	}

	public boolean isViewing() {
		return isViewing;
	}
}