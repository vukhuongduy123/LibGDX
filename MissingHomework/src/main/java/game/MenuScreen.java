package game;

import actor.MenuBackground;
import actor.Title;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import util.StyleUtils;

public class MenuScreen extends BaseScreen {
	@Override
	public void initialize() {
		new MenuBackground(mainStage);
		Title title = new Title(mainStage);

		TextButton startButton = new TextButton("Start", StyleUtils.getTextButtonStyle());
		startButton.addListener((Event e) -> {
			if (!(e instanceof InputEvent) || !((InputEvent) e).getType().equals(InputEvent.Type.touchDown)) {
				return false;
			}
			BaseGame.setActiveScreen(new StoryScreen());
			return false;
		});

		TextButton quitButton = new TextButton("Quit", StyleUtils.getTextButtonStyle());
		quitButton.addListener((Event e) -> {
			if (!(e instanceof InputEvent) || !((InputEvent) e).getType().equals(InputEvent.Type.touchDown)) {
				return false;
			}
			Gdx.app.exit();
			return false;
		});

		uiTable.add(title).colspan(2);
		uiTable.row();
		uiTable.add(startButton);
		uiTable.add(quitButton);

	}

	@Override
	public void update(float dt) {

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
		if (Gdx.input.isKeyPressed(Input.Keys.ENTER)) {
			BaseGame.setActiveScreen(new StoryScreen());
		}
		if (Gdx.input.isKeyPressed(Input.Keys.ESCAPE)) {
			Gdx.app.exit();
		}
		return false;
	}
}
