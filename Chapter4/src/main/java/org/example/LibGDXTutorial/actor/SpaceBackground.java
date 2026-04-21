package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class SpaceBackground extends BaseActor {

	public SpaceBackground(Stage s) {
		super(0, 0, s);
		loadTexture("assets/space.png");
		setSize(800, 600);
		setWorldBounds(this);
	}
}
