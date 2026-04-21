package actor;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;

public class Message extends BaseActor {
	private final Animation<TextureRegion> perfect;
	private final Animation<TextureRegion> great;
	private final Animation<TextureRegion> good;
	private final Animation<TextureRegion> almost;
	private final Animation<TextureRegion> miss;

	private final Animation<TextureRegion> countdown3;
	private final Animation<TextureRegion> countdown2;
	private final Animation<TextureRegion> countdown1;
	private final Animation<TextureRegion> countdownGo;
	private final Animation<TextureRegion> congratulations;
	private final Sound blip;
	private final Sound tone;


	public Message(float x, float y, Stage s) {
		super(x, y, s);
		perfect = loadTexture("assets/perfect.png");
		great = loadTexture("assets/great.png");
		good = loadTexture("assets/good.png");
		almost = loadTexture("assets/almost.png");
		miss = loadTexture("assets/miss.png");

		countdown3 = loadTexture("assets/countdown-3.png");
		countdown2 = loadTexture("assets/countdown-2.png");
		countdown1 = loadTexture("assets/countdown-1.png");
		countdownGo = loadTexture("assets/countdown-go.png");
		congratulations = loadTexture("assets/congratulations.png");
		blip = Gdx.audio.newSound(Gdx.files.internal("assets/blip.wav"));
		tone = Gdx.audio.newSound(Gdx.files.internal("assets/tone.wav"));
	}

	public void pulseFade() {
		setOpacity(1);
		clearActions();
		Action pulseFade = Actions.sequence(
				Actions.scaleTo(1.1f, 1.1f, 0.05f),
				Actions.scaleTo(1.0f, 1.0f, 0.05f),
				Actions.delay(1),
				Actions.fadeOut(0.5f));

		addAction(pulseFade);
	}

	public Animation<TextureRegion> getPerfect() {
		return perfect;
	}

	public Animation<TextureRegion> getGreat() {
		return great;
	}

	public Animation<TextureRegion> getGood() {
		return good;
	}

	public Animation<TextureRegion> getAlmost() {
		return almost;
	}

	public Animation<TextureRegion> getMiss() {
		return miss;
	}

	public void displayCountdown() {
		Action countdown = Actions.sequence(
				Actions.run(() -> setAnimation(countdown3)),
				Actions.run(blip::play),
				Actions.alpha(1),
				Actions.scaleTo(1.1f, 1.1f, 0.05f), Actions.scaleTo(1.0f, 1.0f, 0.05f),
				Actions.delay(0.5f), Actions.fadeOut(0.4f),
				Actions.run(() -> setAnimation(countdown2)),
				Actions.run(blip::play),
				Actions.alpha(1),
				Actions.scaleTo(1.1f, 1.1f, 0.05f), Actions.scaleTo(1.0f, 1.0f, 0.05f),
				Actions.delay(0.5f), Actions.fadeOut(0.4f),
				Actions.run(() -> setAnimation(countdown1)),
				Actions.run(blip::play),
				Actions.alpha(1),
				Actions.scaleTo(1.1f, 1.1f, 0.05f), Actions.scaleTo(1.0f, 1.0f, 0.05f),
				Actions.delay(0.5f), Actions.fadeOut(0.4f),
				Actions.run(() -> setAnimation(countdownGo)),
				Actions.run(tone::play),
				Actions.alpha(1),
				Actions.fadeOut(1));
		addAction(countdown);
	}

	public void displayCongratulations() {
		setOpacity(0);
		setAnimation(congratulations);
		setScale(2);
		addAction(Actions.fadeIn(4));
	}
}