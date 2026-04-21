package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class Whirlpool extends BaseActor {
	private static final String FILE_NAME = "assets/whirlpool.png";

	public Whirlpool(float x, float y, Stage s) {
		super(x, y, s);
		loadAnimationFromSheet(FILE_NAME, 2, 5, 0.1f, false);
		setBoundaryPolygon(8);
	}

	@Override
	public void act(float dt) {
		super.act(dt);
		if (isAnimationFinished()) {
			remove();
		}
	}
}
