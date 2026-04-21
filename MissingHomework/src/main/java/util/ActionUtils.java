package util;

import action.SetAnimationAction;
import action.TypewriterAction;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Action;

public class ActionUtils {

	public static Action setAnimation(Animation<TextureRegion> a) {
		return new SetAnimationAction(a);
	}

	public static Action typewriter(String s) {
		return new TypewriterAction(s);
	}
}
