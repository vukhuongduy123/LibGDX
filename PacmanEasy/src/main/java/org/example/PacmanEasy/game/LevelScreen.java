package org.example.PacmanEasy.game;

import org.example.PacmanEasy.actor.Background;
import org.example.PacmanEasy.actor.BaseActor;
import org.example.PacmanEasy.actor.Item;
import org.example.PacmanEasy.actor.Rock;
import org.example.PacmanEasy.actor.Turtle;
import org.example.PacmanEasy.actor.WinningMessage;
import org.example.PacmanEasy.util.ActorUtils;

public class LevelScreen extends BaseScreen {
	private Turtle turtle;
	private boolean isWin = false;

	@Override
	public void initialize() {
		Background background = new Background(mainStage);
		BaseActor.setWorldBounds(background);

		turtle = new Turtle(0, 0, mainStage);

		new Rock(0, 100, mainStage);
		new Rock(64, 100, mainStage);
		new Rock(128, 100, mainStage);
		new Rock(192, 100, mainStage);
		new Rock(256, 100, mainStage);
		new Rock(320, 100, mainStage);
		new Rock(384, 100, mainStage);
		new Rock(448, 100, mainStage);

		new Rock(64, 264, mainStage);
		new Rock(128, 264, mainStage);
		new Rock(192, 264, mainStage);
		new Rock(256, 264, mainStage);
		new Rock(320, 264, mainStage);
		new Rock(384, 264, mainStage);
		new Rock(448, 264, mainStage);
		new Rock(512, 264, mainStage);
		new Rock(576, 264, mainStage);

		new Item(64, 200, mainStage);
		new Item(128, 200, mainStage);
		new Item(192, 200, mainStage);
		new Item(256, 200, mainStage);
		new Item(320, 200, mainStage);
		new Item(384, 200, mainStage);
		new Item(448, 200, mainStage);
		new Item(512, 200, mainStage);
		new Item(576, 200, mainStage);
	}

	@Override
	public void update(float dt) {
		for (BaseActor rockActor : ActorUtils.getActors(mainStage, Rock.class)) {
			turtle.preventOverlap(rockActor);
		}

		for (BaseActor itemActor : ActorUtils.getActors(mainStage, Item.class)) {
			Item item = (Item) itemActor;
			if (turtle.overlaps(item)) {
				item.collect();
			}
		}

		if (ActorUtils.count(mainStage, Item.class) == 0 && !isWin) {
			isWin = true;
			new WinningMessage(mainStage);
		}
	}
}
