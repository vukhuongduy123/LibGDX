package game;

import actor.BaseActor;
import actor.FallingBox;
import actor.Message;
import actor.TargetBox;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.Align;
import data.SongData;
import util.StyleUtils;

import java.util.ArrayList;
import java.util.List;

public class RhythmScreen extends BaseScreen {
	private List<String> keys;
	private List<Color> colors;
	private List<TargetBox> targetBoxes;
	private List<List<FallingBox>> fallingBoxes;

	private Music gameMusic;
	private SongData songData;

	// how many seconds until NoteBox reaches TargetBox
	private final float leadTime = 3;
	// advanceTimer is set to be leadTime seconds ahead of music time position
	private float advanceTimer;
	private float spawnHeight;
	private float noteSpeed;

	private Message message;
	private Label scoreLabel;
	private int score;
	private int maxScore;
	private Label timeLabel;
	private float songDuration;

	public void initialize() {
		BaseActor background = new BaseActor(0, 0, mainStage);
		background.loadTexture("assets/space.png");
		background.setSize(800, 600);
		BaseActor.setWorldBounds(background);

		keys = new ArrayList<>(List.of("F", "G", "H", "J"));

		colors = new ArrayList<>(List.of(Color.RED, Color.YELLOW, Color.GREEN, Color.BLUE));

		Table targetTable = new Table();
		targetTable.setFillParent(true);
		targetTable.add().colspan(4).expandY();
		targetTable.row();
		mainStage.addActor(targetTable);

		targetBoxes = new ArrayList<>();
		for (int i = 0; i < 4; i++) {
			TargetBox tb = new TargetBox(0, 0, mainStage, keys.get(i), colors.get(i));
			targetBoxes.add(tb);
			targetTable.add(tb).pad(32);
		}

		fallingBoxes = new ArrayList<>();
		for (int i = 0; i < 4; i++) {
			fallingBoxes.add(new ArrayList<>());
		}

		advanceTimer = 0;
		spawnHeight = 650;
		noteSpeed = (spawnHeight - targetBoxes.get(0).getY()) / leadTime;

		TextButton startButton = new TextButton("Start", StyleUtils.getTextButtonStyle());
		startButton.addListener(
				(Event e) -> {
					if (!isTouchDownEvent(e)) {
						return false;
					}

					FileHandle dataFileHandle = Gdx.files.internal("assets/FunkyJunky.key");
					songData = new SongData();
					songData.readFromFile(dataFileHandle);
					songData.resetIndex();

					FileHandle songFileHandle = Gdx.files.internal("assets/" + songData.getSongName());
					gameMusic = Gdx.audio.newMusic(songFileHandle);
					startButton.setVisible(false);

					songDuration = songData.getSongDuration();
					score = 0;
					maxScore = 100 * songData.keyTimeCount();
					scoreLabel.setText("Score: " + score + "\n" + "Max: " + maxScore);
					timeLabel.setText("Time: " + 0 + "\n" + "End: " + (int) songDuration);

					message.displayCountdown();
					return true;
				});

		scoreLabel = new Label("Score: 0" + "\n" + "Max: 0", StyleUtils.getLabelStyle());
		scoreLabel.setAlignment(Align.right);

		timeLabel = new Label("Time: 0" + "\n" + "End: 0", StyleUtils.getLabelStyle());
		timeLabel.setAlignment(Align.right);

		message = new Message(0, 0, uiStage);
		message.setOpacity(0);

		uiTable.pad(10);
		uiTable.add(startButton).width(200).left();
		uiTable.add(timeLabel).width(150);
		uiTable.add(scoreLabel).width(200).right();
		uiTable.row();
		uiTable.add(message).colspan(3).expandX().expandY();
	}

	public void update(float dt) {
		if (songData == null) {
			return;
		}

		if (advanceTimer < leadTime && advanceTimer + dt > leadTime) {
			gameMusic.play();
		}

		if (advanceTimer < leadTime) {
			advanceTimer += dt;
		} else {
			advanceTimer = leadTime + gameMusic.getPosition();
		}

		while (!songData.isFinished() && advanceTimer >= songData.getCurrentKeyTime().getTime()) {
			String key = songData.getCurrentKeyTime().getKey();
			int i = keys.indexOf(key);

			FallingBox fb = new FallingBox(targetBoxes.get(i).getX(), spawnHeight, mainStage);
			fb.setSpeed(noteSpeed);
			fb.setMotionAngle(270);
			fb.setColor(colors.get(i));

			fallingBoxes.get(i).add(fb);

			songData.advanceIndex();
		}

		if (gameMusic.isPlaying()) {
			timeLabel.setText("Time: " + (int) gameMusic.getPosition() + "\n" + "End: " + (int) songDuration);
		}

		// remove FallingBox instances that have passed below the target box
		for (int i = 0; i < 4; i++) {
			List<FallingBox> boxes = fallingBoxes.get(i);
			if (!boxes.isEmpty()) {
				FallingBox fb = boxes.get(0);
				TargetBox tb = targetBoxes.get(i);
				if (fb.getY() < tb.getY() && !fb.overlaps(tb)) {
					message.setAnimation(message.getMiss());
					message.pulseFade();
					boxes.remove(fb);
					fb.setSpeed(0);
					fb.flashOut();
				}
			}
		}

		if (songData.isFinished() && !gameMusic.isPlaying()) {
			message.displayCongratulations();
			songData = null;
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

	@Override
	public boolean keyDown(int keycode) {
		if (songData == null) {
			return false;
		}

		String keyString = Input.Keys.toString(keycode);
		if (keys.contains(keyString)) {
			int i = keys.indexOf(keyString);
			TargetBox tb = targetBoxes.get(i);
			tb.pulse();
			List<FallingBox> boxes = fallingBoxes.get(i);

			if (boxes.isEmpty()) {
				message.setAnimation(message.getMiss());
				message.pulseFade();
			} else {
				FallingBox fb = boxes.get(0);
				float distance = Math.abs(fb.getY() - tb.getY());

				if (distance < 8) {
					message.setAnimation(message.getPerfect());
					score += 100;
				} else if (distance < 16) {
					message.setAnimation(message.getGreat());
					score += 80;
				} else if (distance < 24) {
					message.setAnimation(message.getGood());
					score += 50;
				} else if (distance < 32) {
					message.setAnimation(message.getAlmost());
					score += 20;
				} else {
					message.setAnimation(message.getMiss());
				}

				message.pulseFade();
				scoreLabel.setText("Score: " + score + "\n" + "Max: " + maxScore);

				boxes.remove(fb);
				fb.setSpeed(0);
				fb.flashOut();
			}
		}

		return false;
	}
}