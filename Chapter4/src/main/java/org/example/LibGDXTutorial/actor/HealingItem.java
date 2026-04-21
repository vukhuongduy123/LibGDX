package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;

public class HealingItem extends BaseActor {
	public HealingItem(float x, float y, Stage s) {
		super(x, y, s);
		loadTexture("assets/healing-item.png");

		Action pulse = Actions.sequence(Actions.scaleTo(1.2f, 1.2f, 1), Actions.scaleTo(0.8f, 0.8f, 1));
		addAction(Actions.forever(pulse));
		setBoundaryPolygon(8);
	}
}
