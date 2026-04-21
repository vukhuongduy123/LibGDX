package game;

import data.SongData;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import util.FileUtils;
import util.StyleUtils;

public class RecorderScreen extends BaseScreen {
	private Music music;
	private SongData songData;
	private float lastSongPosition;
	private boolean recording;

	@Override
	public void initialize() {
		recording = false;
		TextButton loadButton = new TextButton("Load Music File", StyleUtils.getTextButtonStyle());
		loadButton.addListener((Event e) -> {
			if (!isTouchDownEvent(e)) {
				return false;
			}
			FileHandle musicFile = FileUtils.getMusicFileHandle();
			music = Gdx.audio.newMusic(musicFile);
			songData = new SongData();
			songData.setSongName(musicFile.name());
			return true;
		});

		TextButton recordButton = new TextButton("Record Keystrokes", StyleUtils.getTextButtonStyle());
		recordButton.addListener((Event e) -> {
			if (!isTouchDownEvent(e)) {
				return false;
			}
			if (!recording) {
				music.play();
				recording = true;
				lastSongPosition = 0;
			}
			return true;
		});
		TextButton saveButton = new TextButton("Save Keystroke File", StyleUtils.getTextButtonStyle());
		saveButton.addListener((Event e) -> {
			if (!isTouchDownEvent(e)) {
				return false;
			}
			FileHandle textFile = FileUtils.getTextFileHandle();
			songData.writeToFile(textFile);
			return true;
		});

		uiTable.add(loadButton);
		uiTable.row();
		uiTable.add(recordButton);
		uiTable.row();
		uiTable.add(saveButton);
	}

	@Override
	public void update(float dt) {
		if (recording) {
			if (music.isPlaying()) {
				lastSongPosition = music.getPosition();
			} else {
				recording = false;
				songData.setSongDuration(lastSongPosition);
			}
		}
	}

	@Override
	public boolean keyDown(int keycode) {
		if (recording) {
			String key = Input.Keys.toString(keycode);
			Float time = music.getPosition();
			songData.addKeyTime(key, time);
		}
		return false;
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
