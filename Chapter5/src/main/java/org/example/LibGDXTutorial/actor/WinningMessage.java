package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;

public class WinningMessage extends BaseActor {
	private static final String FILE_NAME = "assets/you-win.png";

	public WinningMessage(Stage s) {
		super(0, 0, s);

		loadTexture(FILE_NAME);
		centerAtPosition((float) Gdx.graphics.getWidth() / 2, (float) Gdx.graphics.getHeight() / 2);
		setOpacity(0);
		addAction(Actions.delay(1f));
		addAction(Actions.after(Actions.fadeIn(1)));
	}
}
