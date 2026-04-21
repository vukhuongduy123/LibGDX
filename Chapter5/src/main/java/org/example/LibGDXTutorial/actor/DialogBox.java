package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.Align;
import org.example.LibGDXTutorial.util.StyleUtils;

public class DialogBox extends BaseActor {
	private final Label dialogLabel;
	private static final float PADDING = 16;

	public DialogBox(float x, float y, Stage s) {
		super(x, y, s);
		loadTexture("assets/dialog-translucent.png");
		dialogLabel = new Label(" ", StyleUtils.getStyleLabel());
		dialogLabel.setWrap(true);
		dialogLabel.setAlignment(Align.topLeft);
		dialogLabel.setPosition(PADDING, PADDING);
		this.setDialogSize(getWidth(), getHeight());
		this.addActor(dialogLabel);
	}

	public void setDialogSize(float width, float height) {
		this.setSize(width, height);
		dialogLabel.setWidth(width - 2 * PADDING);
		dialogLabel.setHeight(height - 2 * PADDING);
	}

	public void setText(String text) {
		dialogLabel.setText(text);
	}

	public void setFontScale(float scale) {
		dialogLabel.setFontScale(scale);
	}

	public void setFontColor(Color color) {
		dialogLabel.setColor(color);
	}

	public void setBackgroundColor(Color color) {
		this.setColor(color);
	}

	public void alignTopLeft() {
		dialogLabel.setAlignment(Align.topLeft);
	}

	public void alignCenter() {
		dialogLabel.setAlignment(Align.center);
	}
}
