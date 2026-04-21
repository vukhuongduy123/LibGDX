package org.example.LibGDXTutorial;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import org.example.LibGDXTutorial.actor.DefaultActor;
import org.example.LibGDXTutorial.actor.Turtle;

public class StarfishCollector extends GameDefault {
	private Turtle turtle;
	private DefaultActor starfish;
	private DefaultActor winMessage;


	@SuppressWarnings("SameParameterValue")
	private void setActorProperties(DefaultActor actor, String texturePath) {
		actor.setTexture(new Texture(Gdx.files.internal(texturePath)));
	}

	private void setActorProperties(DefaultActor actor, String texturePath, float x, float y, boolean isVisible) {
		actor.setTexture(new Texture(Gdx.files.internal(texturePath)));
		actor.setPosition(x, y);
		actor.setVisible(isVisible);
	}

	@Override
	public void initialize() {
		DefaultActor ocean = new DefaultActor();
		setActorProperties(ocean, "assets/water.jpg");
		mainStage.addActor(ocean);

		starfish = new DefaultActor();
		setActorProperties(starfish, "assets/starfish.png", 380, 380, true);
		mainStage.addActor(starfish);

		turtle = new Turtle();
		setActorProperties(turtle, "assets/turtle-1.png", 20, 20, true);
		mainStage.addActor(turtle);

		winMessage = new DefaultActor();
		setActorProperties(winMessage, "assets/you-win.png", 180, 180, false);
		mainStage.addActor(winMessage);
	}

	@Override
	public void update(float dt) {
		// check user input
		if (turtle.overlaps(starfish)) {
			starfish.remove();
			winMessage.setVisible(true);
		}

		Gdx.gl.glClearColor(0, 0, 0, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		mainStage.draw();
	}
}
