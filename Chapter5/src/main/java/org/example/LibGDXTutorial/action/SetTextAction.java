package org.example.LibGDXTutorial.action;

import com.badlogic.gdx.scenes.scene2d.Action;
import org.example.LibGDXTutorial.actor.DialogBox;

public class SetTextAction extends Action {
	protected String textToDisplay;

	public SetTextAction(String t) {
		textToDisplay = t;
	}

	@Override
	public boolean act(float dt) {
		DialogBox db = (DialogBox) target;
		db.setText(textToDisplay);
		return true;
	}
}
