package org.example.LibGDXTutorial.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.scenes.scene2d.Event;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import org.example.LibGDXTutorial.actor.BaseActor;
import org.example.LibGDXTutorial.util.StyleUtils;

public class MenuScreen extends BaseScreen {
	public void initialize() {
		BaseActor ocean = new BaseActor(0, 0, mainStage);
		ocean.loadTexture("assets/water.jpg");
		ocean.setSize(800, 600);

		BaseActor title = new BaseActor(0, 0, mainStage);
		title.loadTexture("assets/starfish-collector.png");
		title.centerAtPosition(400, 300);
		title.moveBy(0, 100);

		TextButton startButton = new TextButton("Start", StyleUtils.getTextButtonStyle());
		startButton.setPosition(150, 150);
		uiStage.addActor(startButton);
		startButton.addListener((Event e) -> {
			if (!(e instanceof InputEvent) || !((InputEvent) e).getType().equals(InputEvent.Type.touchDown)) {
				return false;
			}
			StarfishGame.setActiveScreen(new StoryScreen());
			return false;
		});

		TextButton quitButton = new TextButton("Quit", StyleUtils.getTextButtonStyle());
		quitButton.setPosition(500, 150);
		uiStage.addActor(quitButton);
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

	public void update(float dt) {
		if (Gdx.input.isKeyPressed(Input.Keys.S)) {
			StarfishGame.setActiveScreen(new LevelScreen());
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
		if (Gdx.input.isKeyPressed(Input.Keys.ENTER)) {
			StarfishGame.setActiveScreen(new LevelScreen());
		}
		if (Gdx.input.isKeyPressed(Input.Keys.ESCAPE)) {
			Gdx.app.exit();
		}
		return false;
	}
}