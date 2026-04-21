package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;

public abstract class Message extends BaseActor {

	protected abstract String getAsset();

	public Message(float x, float y, Stage s) {
		super(x, y, s);

		loadTexture(getAsset());
		centerAtPosition(400, 300);
		setOpacity(0);
		addAction(Actions.fadeIn(1));
	}
}
