package org.example.PacmanEasy.actor;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;

public class Item extends BaseActor{
	public Item(float x, float y, Stage s) {
		super(x, y, s);

		loadTexture("assets/strawberry.png");
	}

	public void collect() {
		clearActions();
		addAction(Actions.fadeOut(1));
		addAction(Actions.after(Actions.removeActor()));
	}
}
