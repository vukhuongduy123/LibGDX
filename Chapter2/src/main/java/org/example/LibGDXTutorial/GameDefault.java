package org.example.LibGDXTutorial;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;

public abstract class GameDefault extends Game {
	protected Stage mainStage;

	public abstract void initialize();

	// render method remains the same
	public abstract void update(float dt);

	@Override
	public void create() {
		mainStage = new Stage();
		initialize();
	}

	// Game loop stages:
	// (1) process input
	// (2) update state of game world
	// (3) render the graphics
	@Override
	public void render() {
		float dt = Gdx.graphics.getDeltaTime();

		// act method
		mainStage.act(dt);

		// defined by user
		update(dt);

		// clear the screen
		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

		// draw the graphics
		mainStage.draw();
	}
}
