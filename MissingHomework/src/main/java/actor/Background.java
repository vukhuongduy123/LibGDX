package actor;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class Background extends BaseActor {
	public Animation<TextureRegion> hallway;
	public Animation<TextureRegion> classroom;
	public Animation<TextureRegion> scienceLab;
	public Animation<TextureRegion> library;

	public Background(float x, float y, Stage s) {
		super(x, y, s);
		hallway = loadTexture("assets/bg-hallway.jpg");
		classroom = loadTexture("assets/bg-classroom.jpg");
		scienceLab = loadTexture("assets/bg-science-lab.jpg");
		library = loadTexture("assets/bg-library.jpg");
		setSize(800, 600);
	}
}
