package org.example.PacmanEasy;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import org.example.PacmanEasy.game.PacmanGame;

public class Launcher {
	public static void main(String[] args) {
		Lwjgl3ApplicationConfiguration configuration = new Lwjgl3ApplicationConfiguration();
		configuration.setTitle("Turtle Tutorial");
		configuration.setWindowedMode(640, 480);

		new Lwjgl3Application(new PacmanGame(), configuration);
	}
}
