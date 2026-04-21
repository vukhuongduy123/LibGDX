package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class Ocean extends BaseActor {
	private static final String FILE_NAME = "assets/water.jpg";

	public Ocean(float x, float y, Stage s) {
		super(x, y, s);

		loadTexture(FILE_NAME);
		setSize(1200, 900);
	}
}
