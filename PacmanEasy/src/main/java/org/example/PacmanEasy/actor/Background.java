package org.example.PacmanEasy.actor;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class Background extends BaseActor {
	public Background(Stage s) {
		super(0, 0, s);

		loadTexture("assets/background.jpg");
		setSize(640, 480);
	}
}
