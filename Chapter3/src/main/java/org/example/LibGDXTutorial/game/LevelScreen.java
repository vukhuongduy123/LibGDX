package org.example.LibGDXTutorial.game;

import org.example.LibGDXTutorial.actor.BaseActor;
import org.example.LibGDXTutorial.actor.Ocean;
import org.example.LibGDXTutorial.actor.Rock;
import org.example.LibGDXTutorial.actor.Starfish;
import org.example.LibGDXTutorial.actor.Turtle;
import org.example.LibGDXTutorial.actor.Whirlpool;
import org.example.LibGDXTutorial.actor.WinningMessage;

public class LevelScreen extends BaseScreen {
	private Turtle turtle;
	private boolean isWin;

	@Override
	public void initialize() {
		Ocean ocean = new Ocean(0, 0, mainStage);
		BaseActor.setWorldBounds(ocean);

		turtle = new Turtle(20, 20, mainStage);

		new Starfish(400, 400, mainStage);
		new Starfish(500, 100, mainStage);
		new Starfish(100, 450, mainStage);
		new Starfish(200, 250, mainStage);

		new Rock(200, 150, mainStage);
		new Rock(100, 300, mainStage);
		new Rock(300, 350, mainStage);
		new Rock(450, 200, mainStage);

		isWin = false;
	}

	@Override
	public void update(float dt) {
		for (BaseActor rockActor : BaseActor.getActors(mainStage, Rock.class)) {
			turtle.preventOverlap(rockActor);
		}

		for (BaseActor starfishActor : BaseActor.getActors(mainStage, Starfish.class)) {
			Starfish starfish = (Starfish) starfishActor;
			if (turtle.overlaps(starfish) && !starfish.isCollected()) {
				starfish.collect();

				Whirlpool whirl = new Whirlpool(0, 0, mainStage);
				whirl.centerAtActor(starfish);
				whirl.setOpacity(0.25f);
			}
		}

		if (BaseActor.count(mainStage, Starfish.class) == 0 && !isWin) {
			new WinningMessage(uiStage);
		}

	}
}
