package util;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

public class StyleUtils {
	private final static Label.LabelStyle label;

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
	}

	public static Label.LabelStyle getStyleLabel() {
		return label;
	}

	public static Button getButton(String path) {
		Button.ButtonStyle buttonStyle = new Button.ButtonStyle();
		Texture texture = new Texture(Gdx.files.internal(path));
		TextureRegion buttonRegion = new TextureRegion(texture);
		buttonStyle.up = new TextureRegionDrawable(buttonRegion);
		Button button = new Button(buttonStyle);
		button.setColor(Color.CYAN);
		return button;
	}

	public static TextButton getTextButton(String label, String path) {
		TextButton.TextButtonStyle textButtonStyle = new TextButton.TextButtonStyle();
		Texture buttonTex = new Texture(Gdx.files.internal(path));
		NinePatch buttonPatch = new NinePatch(buttonTex, 24, 24, 24, 24);
		textButtonStyle.up = new NinePatchDrawable(buttonPatch);
		textButtonStyle.font = StyleUtils.label.font;
		textButtonStyle.fontColor = Color.GRAY;
		return new TextButton(label, textButtonStyle);
	}

}
