package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class LosingMessage extends Message {
	public LosingMessage(float x, float y, Stage s) {
		super(x, y, s);
	}

	@Override
	protected String getAsset() {
		return "assets/message-lose.png";
	}
}
