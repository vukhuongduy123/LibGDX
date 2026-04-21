package org.example.LibGDXTutorial.actor;

import com.badlogic.gdx.scenes.scene2d.Actor;
import org.example.LibGDXTutorial.scene.SceneSegment;

import java.util.ArrayList;
import java.util.List;

public class Scene extends Actor {
	private final List<SceneSegment> segments;
	private int index;

	public Scene() {
		super();
		segments = new ArrayList<>();
		index = -1;
	}

	public void addSegment(SceneSegment segment) {
		segments.add(segment);
	}

	public void clearSegments() {
		segments.clear();
	}

	public void start() {
		index = 0;
		segments.get(index).start();
	}

	public void act(float dt) {
		if (isSegmentFinished() && !isLastSegment()) {
			loadNextSegment();
		}
	}

	public boolean isSegmentFinished() {
		return segments.get(index).isFinished();
	}

	public boolean isLastSegment() {
		return (index >= segments.size() - 1);
	}

	public void loadNextSegment() {
		if (isLastSegment()) {
			return;
		}
		segments.get(index).finish();
		index++;
		segments.get(index).start();
	}

	public boolean isSceneFinished() {
		return (isLastSegment() && isSegmentFinished());
	}

}
