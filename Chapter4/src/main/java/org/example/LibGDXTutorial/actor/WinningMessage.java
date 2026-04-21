package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class WinningMessage extends Message {

	public WinningMessage(float x, float y, Stage s) {
		super(x, y, s);
	}

	@Override
	protected String getAsset() {
		return "assets/message-win.png";
	}
}
