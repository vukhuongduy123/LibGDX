package org.example.LibGDXTutorial.game;

public class SpaceRockGame extends BaseGame {
	@Override
	public void create() {
		super.create();
		setActiveScreen(new LevelScreen());
	}
}
