package org.example.PacmanEasy.game;

public class PacmanGame extends BaseGame {
	@Override
	public void create() {
		setActiveScreen(new LevelScreen());
	}
}
