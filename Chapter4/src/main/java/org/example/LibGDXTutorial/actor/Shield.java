package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;

public class Shield extends BaseActor {
	private int power;

	public Shield(float x, float y, Stage s) {
		super(x, y, s);

		loadTexture("assets/shields.png");
		Action pulse = Actions.sequence(Actions.scaleTo(1.05f, 1.05f, 1), Actions.scaleTo(0.95f, 0.95f, 1));
		addAction(Actions.forever(pulse));
		power = 100;
	}

	@Override
	public void act(float dt) {
		super.act(dt);

		setOpacity(power / 100f);
		if (power <= 0) {
			setVisible(false);
		}
	}

	public int getPower() {
		return power;
	}


	public void setPower(int power) {
		this.power = power;
	}
}
