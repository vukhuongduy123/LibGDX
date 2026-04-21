package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class Rock extends BaseActor {
	private final static String FILE_NAME = "assets/rock.png";

	public Rock(float x, float y, Stage s) {
		super(x, y, s);

		loadTexture(FILE_NAME);
		setBoundaryPolygon(8);
	}
}
