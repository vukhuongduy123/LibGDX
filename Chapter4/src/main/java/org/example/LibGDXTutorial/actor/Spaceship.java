package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class Spaceship extends BaseActor {
	private static final float DEGREES_PER_SECOND = 120; // rotation speed
	private final Thrusters thrusters;
	private final Shield shield;
	private boolean isVulnerable;
	private float timeSinceVulnerability = 0.0f;
	private int lastShieldPower = Integer.MIN_VALUE;

	public Spaceship(float x, float y, Stage s) {
		super(x, y, s);
		loadTexture("assets/spaceship.png");
		setBoundaryPolygon(8);

		setAcceleration(200f);
		setMaxSpeed(100f);
		setDeceleration(10f);

		thrusters = new Thrusters(0, 0, s);
		addActor(thrusters);
		thrusters.setPosition(-thrusters.getWidth(), getHeight() / 2 - thrusters.getHeight() / 2);

		shield = new Shield(0, 0, s);
		addActor(shield);
		shield.centerAtPosition(getWidth() / 2, getHeight() / 2);

		isVulnerable = true;
	}

	public void wrap() {
		if (getStage() == null) {
			return;
		}
		Warp warp1 = new Warp(0, 0, this.getStage());
		warp1.centerAtActor(this);
		setPosition(MathUtils.random(800), MathUtils.random(600));
		Warp warp2 = new Warp(0, 0, this.getStage());
		warp2.centerAtActor(this);
	}

	public void shoot() {
		if (getStage() == null) {
			return;
		}
		Laser laser = new Laser(0, 0, this.getStage());
		laser.centerAtActor(this);
		laser.setRotation(this.getRotation());
		laser.setMotionAngle(this.getRotation());
	}

	@Override
	public void act(float dt) {
		super.act(dt);

		if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
			rotateBy(DEGREES_PER_SECOND * dt);
		}
		if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
			rotateBy(-DEGREES_PER_SECOND * dt);
		}

		if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
			accelerateAtAngle(getRotation());
			thrusters.setVisible(true);
		} else {
			thrusters.setVisible(false);
		}


		if (!isVulnerable && timeSinceVulnerability <= 1.0f) {
			if (lastShieldPower == Integer.MIN_VALUE) {
				lastShieldPower = shield.getPower();
			}

			timeSinceVulnerability += dt;
			shield.setPower(Integer.MAX_VALUE);
			setOpacity(0.2f);
		} else if (timeSinceVulnerability > 1.0f) {
			isVulnerable = true;
			shield.setPower(lastShieldPower);
			lastShieldPower = Integer.MIN_VALUE;
			timeSinceVulnerability = 0.0f;
			setOpacity(1.0f);
		}

		applyPhysics(dt);
		wrapAroundWorld();
	}

	public int getShieldPower() {
		return shield.getPower();
	}

	public void setShieldPower(int power) {
		shield.setPower(power);
	}

	public void invulnerable() {
		isVulnerable = false;
		timeSinceVulnerability = 0.0f;
	}

	public boolean isInvulnerable() {
		return isVulnerable;
	}

}
