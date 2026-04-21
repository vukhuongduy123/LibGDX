package org.example.LibGDXTutorial.game;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import org.example.LibGDXTutorial.actor.Explosion;
import org.example.LibGDXTutorial.actor.HealingItem;
import org.example.LibGDXTutorial.actor.Laser;
import org.example.LibGDXTutorial.actor.LosingMessage;
import org.example.LibGDXTutorial.actor.Rock;
import org.example.LibGDXTutorial.actor.SpaceBackground;
import org.example.LibGDXTutorial.actor.Spaceship;
import org.example.LibGDXTutorial.actor.WinningMessage;
import org.example.LibGDXTutorial.util.ActorUtils;
import org.example.LibGDXTutorial.util.LabelStyleUtils;

public class LevelScreen extends BaseScreen {
	private Spaceship spaceship;
	private boolean gameOver;
	private Label shieldPowerLabel;

	@Override
	public void initialize() {
		new SpaceBackground(mainStage);
		spaceship = new Spaceship(400, 300, mainStage);

		new Rock(600, 500, mainStage);
		new Rock(600, 300, mainStage);
		new Rock(600, 100, mainStage);
		new Rock(400, 100, mainStage);
		new Rock(200, 100, mainStage);
		new Rock(200, 300, mainStage);
		new Rock(200, 500, mainStage);
		new Rock(400, 500, mainStage);

		shieldPowerLabel = new Label("Shield Power", LabelStyleUtils.getStyleLabel());
		shieldPowerLabel.setColor(Color.CYAN);
		shieldPowerLabel.setPosition(20, 520);
		uiStage.addActor(shieldPowerLabel);

		gameOver = false;
	}

	@Override
	public void update(float dt) {
		for (Rock rock : ActorUtils.getActors(mainStage, Rock.class)) {
			boolean isRockRemoved = false;
			if (spaceship.isInvulnerable() && rock.overlaps(spaceship)) {
				if (spaceship.getShieldPower() <= 0) {
					Explosion explosion = new Explosion(0, 0, mainStage);
					explosion.centerAtActor(spaceship);
					spaceship.remove();
				} else {
					spaceship.setShieldPower(spaceship.getShieldPower() - 34);
					spaceship.invulnerable();
					isRockRemoved = true;
				}
			}

			for (Laser laser : ActorUtils.getActors(mainStage, Laser.class)) {
				if (laser.overlaps(rock)) {
					laser.remove();
					isRockRemoved = true;
				}
			}

			if (isRockRemoved) {
				Explosion boom = new Explosion(0, 0, mainStage);
				boom.centerAtActor(rock);
				if (rock.getScaleX() > 0.5f) {
					{
						Rock smallerRock = new Rock(0, 0, mainStage);
						smallerRock.centerAtActor(rock);
						smallerRock.setScale(rock.getScaleX() * 0.5f);
					}
					{
						Rock smallerRock = new Rock(0, 0, mainStage);
						smallerRock.centerAtActor(rock);
						smallerRock.setScale(rock.getScaleX() * 0.5f);
					}
				}
				if (MathUtils.random() >= 0.5f) {
					HealingItem healingItem = new HealingItem(0, 0, mainStage);
					healingItem.centerAtActor(rock);
				}

				rock.remove();
			}
		}

		for (HealingItem item : ActorUtils.getActors(mainStage, HealingItem.class)) {
			if (item.overlaps(spaceship)) {
				spaceship.setShieldPower(100);
				item.remove();
			}
		}

		if (!gameOver && ActorUtils.count(mainStage, Rock.class) == 0) {
			gameOver = true;
			new WinningMessage(0, 0, uiStage);
		}

		if (!gameOver && ActorUtils.count(mainStage, Spaceship.class) == 0) {
			gameOver = true;
			new LosingMessage(0, 0, uiStage);
		}

		shieldPowerLabel.setText("Shield Power: " + (spaceship.getShieldPower() == Integer.MAX_VALUE ? "Infinity" :
													 spaceship.getShieldPower()));

	}

	@Override
	public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
		return false;
	}

	@Override
	public boolean scrolled(float amountX, float amountY) {
		return false;
	}

	@Override
	public boolean keyDown(int keycode) {
		if (keycode == Input.Keys.X) {
			spaceship.wrap();
		}
		if (keycode == Input.Keys.SPACE) {
			spaceship.shoot();
		}
		return false;
	}
}
