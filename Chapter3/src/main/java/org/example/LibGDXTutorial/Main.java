package org.example.LibGDXTutorial;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import org.example.LibGDXTutorial.game.StarfishGame;

public class Main {
	public static void main(String[] args) {
		Lwjgl3ApplicationConfiguration configuration = new Lwjgl3ApplicationConfiguration();
		configuration.setTitle("Starfish Tutorial");
		configuration.setWindowedMode(800, 600);
		new Lwjgl3Application(new StarfishGame(), configuration);
	}
}
