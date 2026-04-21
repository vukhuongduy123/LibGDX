package org.example.PacmanEasy.util;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import org.example.PacmanEasy.actor.BaseActor;

import java.util.ArrayList;
import java.util.List;

public class ActorUtils {
	/**
	 * Retrieves a list of all instances of the object from the given stage with the given class name
	 * or whose class extends the class with the given name.
	 * If no instances exist, returns an empty list.
	 * Useful when coding interactions between different types of game objects in update method.
	 *
	 * @param stage     Stage containing BaseActor instances
	 * @param clazz 	type of actor
	 * @return list of instances of the object in stage which extend with the given class name
	 */
	public static List<BaseActor> getActors(Stage stage, Class<?> clazz) {
		List<BaseActor> actors = new ArrayList<>();
		for (Actor a : stage.getActors()) {
			assert clazz != null;
			if (clazz.isInstance(a)) {
				actors.add((BaseActor) a);
			}
		}

		return actors;
	}

	/**
	 * Returns number of instances of a given class (that extends BaseActor).
	 *
	 * @param clazz type of actor
	 * @return number of instances of the class
	 */
	public static int count(Stage stage, Class<?> clazz) {
		return getActors(stage, clazz).size();
	}
}
