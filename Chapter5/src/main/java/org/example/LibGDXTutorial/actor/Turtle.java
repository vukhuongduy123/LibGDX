package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class Turtle extends BaseActor {
	private static final String[] FILE_NAMES =
			new String[]{"assets/turtle-1.png", "assets/turtle-2.png", "assets/turtle-3.png", "assets/turtle-4.png", "assets/turtle-5.png", "assets/turtle-6.png"};

	public Turtle(float x, float y, Stage s) {
		super(x, y, s);

		setAcceleration(400);
		setMaxSpeed(100);
		setDeceleration(400);
		loadAnimationFromFiles(FILE_NAMES, 0.1f, true);
		setBoundaryPolygon(8);
	}

	@Override
	public void act(float dt) {
		super.act(dt);
		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			accelerateAtAngle(180);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			accelerateAtAngle(0);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
			accelerateAtAngle(90);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
			accelerateAtAngle(270);
		}

		applyPhysics(dt);
		setAnimationPaused(!isMoving());
		if (getSpeed() > 0) {
			setRotation(getMotionAngle());
		}
		boundToWorld();
		alignCamera();
	}
}
