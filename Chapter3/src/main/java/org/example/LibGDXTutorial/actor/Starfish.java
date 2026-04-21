package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;

public class Starfish extends BaseActor {
	private static final String FILE_NAME = "assets/starfish.png";

	private boolean isCollected = false;

	public Starfish(float x, float y, Stage s) {
		super(x, y, s);
		loadTexture(FILE_NAME);
		setBoundaryPolygon(8);
		Action spin = Actions.rotateBy(30, 1);
		this.addAction(Actions.forever(spin));
	}

	public void collect() {
		isCollected = true;
		clearActions();
		addAction(Actions.fadeOut(1));
		addAction(Actions.after(Actions.removeActor()));
	}

	@SuppressWarnings("BooleanMethodIsAlwaysInverted")
	public boolean isCollected() {
		return isCollected;
	}
}
