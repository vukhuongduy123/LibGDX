package action;

import actor.BaseActor;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Action;

public class SetAnimationAction extends Action {
	protected Animation<TextureRegion> animationToDisplay;

	public SetAnimationAction(Animation<TextureRegion> a) {
		animationToDisplay = a;
	}

	@Override
	public boolean act(float dt) {
		BaseActor ba = (BaseActor) target;
		ba.setAnimation(animationToDisplay);
		return true;
	}
}
