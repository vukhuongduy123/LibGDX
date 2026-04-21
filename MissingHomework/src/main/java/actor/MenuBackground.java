package actor;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class MenuBackground extends BaseActor {

	public MenuBackground(Stage s) {
		super(0, 0, s);

		loadTexture("assets/notebook.jpg");
		setSize(800, 600);
	}
}
