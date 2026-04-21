package org.example.LibGDXTutorial.util;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;

public class StyleUtils {
	private final static Label.LabelStyle label;
	private final static TextButton.TextButtonStyle restartButtonStyle;
	private final static TextButton.TextButtonStyle textButtonStyle;

	static {
		FreeTypeFontGenerator fontGenerator =
				new FreeTypeFontGenerator(Gdx.files.internal("assets/OpenSans.ttf"));
		FreeTypeFontGenerator.FreeTypeFontParameter fontParameters = new FreeTypeFontGenerator.FreeTypeFontParameter();
		fontParameters.size = 48;
		fontParameters.color = Color.WHITE;
		fontParameters.borderWidth = 2;
		fontParameters.borderColor = Color.BLACK;
		fontParameters.borderStraight = true;
		fontParameters.minFilter = Texture.TextureFilter.Linear;
		fontParameters.magFilter = Texture.TextureFilter.Linear;

		BitmapFont customFont = fontGenerator.generateFont(fontParameters);

		label = new Label.LabelStyle();
		label.font = customFont;

		restartButtonStyle = new TextButton.TextButtonStyle();

		{
			Texture buttonTex = new Texture(Gdx.files.internal("assets/undo.png"));
			NinePatch buttonPatch = new NinePatch(buttonTex, 24, 24, 24, 24);
			restartButtonStyle.up = new NinePatchDrawable(buttonPatch);
			restartButtonStyle.font = customFont;
			restartButtonStyle.fontColor = Color.GRAY;
		}
		{
			textButtonStyle = new TextButton.TextButtonStyle();
			Texture buttonTex = new Texture(Gdx.files.internal("assets/button.png"));
			NinePatch buttonPatch = new NinePatch(buttonTex, 24, 24, 24, 24);
			textButtonStyle.up = new NinePatchDrawable(buttonPatch);
			textButtonStyle.font = customFont;
			textButtonStyle.fontColor = Color.GRAY;
		}
	}

	public static Label.LabelStyle getStyleLabel() {
		return label;
	}

	public static TextButton.TextButtonStyle getRestartButtonStyle() {
		return restartButtonStyle;
	}

	public static TextButton.TextButtonStyle getTextButtonStyle() {
		return textButtonStyle;
	}
}
