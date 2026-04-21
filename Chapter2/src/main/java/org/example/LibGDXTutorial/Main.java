package org.example.LibGDXTutorial;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;

public class Main {
	public static void main(String[] args) {
		Game myGame = new StarfishCollector();
		Lwjgl3ApplicationConfiguration configuration = new Lwjgl3ApplicationConfiguration();
		configuration.setWindowedMode(800, 600);
		configuration.setResizable(true);
		configuration.setTitle("My first game");
		new Lwjgl3Application(myGame, configuration);
	}
}
