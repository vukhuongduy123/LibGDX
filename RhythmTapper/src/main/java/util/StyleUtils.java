package util;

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
	private final static Label.LabelStyle labelStyle;
	private final static TextButton.TextButtonStyle textButtonStyle;

	static {
		FreeTypeFontGenerator fontGenerator =
				new FreeTypeFontGenerator(Gdx.files.internal("assets/Kirsty.ttf"));
		FreeTypeFontGenerator.FreeTypeFontParameter fontParameters = new FreeTypeFontGenerator.FreeTypeFontParameter();
		fontParameters.size = 32;
		fontParameters.color = Color.WHITE;
		fontParameters.borderWidth = 2;
		fontParameters.borderColor = Color.BLACK;
		fontParameters.borderStraight = true;
		fontParameters.minFilter = Texture.TextureFilter.Linear;
		fontParameters.magFilter = Texture.TextureFilter.Linear;

		BitmapFont customFont = fontGenerator.generateFont(fontParameters);

		labelStyle = new Label.LabelStyle();
		labelStyle.font = customFont;

		{
			textButtonStyle = new TextButton.TextButtonStyle();
			Texture buttonTex = new Texture(Gdx.files.internal("assets/button.png"));
			NinePatch buttonPatch = new NinePatch(buttonTex, 24, 24, 24, 24);
			textButtonStyle.up = new NinePatchDrawable(buttonPatch);
			textButtonStyle.font = customFont;
			textButtonStyle.fontColor = Color.GRAY;
		}
	}
	public static Label.LabelStyle getLabelStyle() {
		return labelStyle;
	}

	public static TextButton.TextButtonStyle getTextButtonStyle() {
		return textButtonStyle;
	}
}
