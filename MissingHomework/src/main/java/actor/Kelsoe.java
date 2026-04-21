package actor;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class Kelsoe extends BaseActor {
	public Animation<TextureRegion> normal;
	public Animation<TextureRegion> sad;
	public Animation<TextureRegion> lookLeft;
	public Animation<TextureRegion> lookRight;

	public Kelsoe(float x, float y, Stage s) {
		super(x, y, s);
		normal = loadTexture("assets/kelsoe-normal.png");
		sad = loadTexture("assets/kelsoe-sad.png");
		lookLeft = loadTexture("assets/kelsoe-look-left.png");
		lookRight = loadTexture("assets/kelsoe-look-right.png");
	}
}
