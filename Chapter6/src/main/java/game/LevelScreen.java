package game;

import actor.BaseActor;
import actor.DialogBox;
import actor.Ocean;
import actor.Rock;
import actor.Sign;
import actor.Starfish;
import actor.Turtle;
import actor.Whirlpool;
import actor.WinningMessage;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import util.ActorUtils;
import util.StyleUtils;

public class LevelScreen extends BaseScreen {
	private Turtle turtle;
	private boolean isWin;
	private Label label;
	private DialogBox dialogBox;
	private float audioVolume;
	private Sound waterDrop;
	private Music instrumental;
	private Music oceanSurf;

	@Override
	public void initialize() {
		Ocean ocean = new Ocean(0, 0, mainStage);
		BaseActor.setWorldBounds(ocean);

		turtle = new Turtle(20, 20, mainStage);

		new Starfish(400, 400, mainStage);
		new Starfish(500, 100, mainStage);
		new Starfish(100, 450, mainStage);
		new Starfish(200, 250, mainStage);

		new Rock(200, 150, mainStage);
		new Rock(100, 300, mainStage);
		new Rock(300, 350, mainStage);
		new Rock(450, 200, mainStage);

		label = new Label("Starfish Left: ", StyleUtils.getStyleLabel());
		label.setColor(Color.CYAN);
		label.setPosition(20, 520);
		uiStage.addActor(label);

		Button restartButton = StyleUtils.getButton("assets/undo.png");
		restartButton.setColor(Color.CYAN);
		restartButton.setPosition(720, 520);

		uiStage.addActor(restartButton);
		restartButton.addListener((Event e) -> {
			if (!isTouchDownEvent(e)) {
				return false;
			}

			instrumental.dispose();
			oceanSurf.dispose();

			StarfishGame.setActiveScreen(new LevelScreen());
			return false;
		});
		Button muteButton = StyleUtils.getButton("assets/audio.png");
		muteButton.addListener((Event e) -> {
			if (!isTouchDownEvent(e)) {
				return false;
			}
			audioVolume = 1 - audioVolume;
			instrumental.setVolume(audioVolume);
			oceanSurf.setVolume(audioVolume);
			return true;
		});
		uiStage.addActor(muteButton);

		{
			Sign sign = new Sign(20, 400, mainStage);
			sign.setText("West Starfish Bay");
		}
		{
			Sign sign = new Sign(600, 300, mainStage);
			sign.setText("East Starfish Bay");
		}

		dialogBox = new DialogBox(0, 0, uiStage);
		dialogBox.setBackgroundColor(Color.TAN);
		dialogBox.setFontColor(Color.BROWN);
		dialogBox.setDialogSize(600, 100);
		dialogBox.setFontScale(0.80f);
		dialogBox.alignCenter();
		dialogBox.setVisible(false);

		waterDrop = Gdx.audio.newSound(Gdx.files.internal("assets/Water_Drop.ogg"));
		instrumental = Gdx.audio.newMusic(Gdx.files.internal("assets/Master_of_the_Feast.ogg"));
		oceanSurf = Gdx.audio.newMusic(Gdx.files.internal("assets/Ocean_Waves.ogg"));
		audioVolume = 1.00f;
		instrumental.setLooping(true);
		instrumental.setVolume(audioVolume);
		instrumental.play();
		oceanSurf.setLooping(true);
		oceanSurf.setVolume(audioVolume);
		oceanSurf.play();

		uiTable.pad(10);
		uiTable.add(label).top();
		uiTable.add().expandX().expandY();
		uiTable.add(restartButton).top();
		uiTable.add(muteButton).top();
		uiTable.row();
		uiTable.add(dialogBox).colspan(3);

		isWin = false;
	}

	@Override
	public void update(float dt) {
		for (Rock rock : ActorUtils.getActors(mainStage, Rock.class)) {
			turtle.preventOverlap(rock);
		}

		for (Starfish starfish : ActorUtils.getActors(mainStage, Starfish.class)) {
			if (turtle.overlaps(starfish) && !starfish.isCollected()) {
				starfish.collect();
				waterDrop.play(audioVolume);

				Whirlpool whirl = new Whirlpool(0, 0, mainStage);
				whirl.centerAtActor(starfish);
				whirl.setOpacity(0.25f);
			}
		}

		for (Sign sign : ActorUtils.getActors(mainStage, Sign.class)) {
			turtle.preventOverlap(sign);
			boolean isSignNearby = turtle.isWithinDistance(4, sign);
			if (isSignNearby && !sign.isViewing()) {
				dialogBox.setText(sign.getText());
				dialogBox.setVisible(true);
				sign.setViewing(true);
			}

			if (sign.isViewing() && !isSignNearby) {
				dialogBox.setText(" ");
				dialogBox.setVisible(false);
				sign.setViewing(false);
			}
		}

		int starfishLeft = ActorUtils.count(mainStage, Starfish.class);
		label.setText("Starfish Left: " + starfishLeft);

		if (starfishLeft == 0 && !isWin) {
			new WinningMessage(uiStage);
		}

	}

	@Override
	public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
		return false;
	}

	@Override
	public boolean scrolled(float amountX, float amountY) {
		return false;
	}
}
