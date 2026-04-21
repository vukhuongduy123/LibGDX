package action;

import actor.DialogBox;

public class TypewriterAction extends SetTextAction {
	private float elapsedTime;
	private static final float CHARACTER_PER_SECOND = 30;
	private static final int MAX_DISPLAY_CHARACTERS = 33;

	public TypewriterAction(String t) {
		super(t);
		elapsedTime = 0;
	}

	@Override
	public boolean act(float dt) {
		elapsedTime += dt;
		int numberOfCharacters = (int) (elapsedTime * CHARACTER_PER_SECOND);
		if (numberOfCharacters > textToDisplay.length()) {
			numberOfCharacters = textToDisplay.length();
		}
		// TODO: display full word not just by character
		int displayPosition = numberOfCharacters > MAX_DISPLAY_CHARACTERS ?
							 (MAX_DISPLAY_CHARACTERS * (numberOfCharacters / MAX_DISPLAY_CHARACTERS)) : 0;

		String partialText = textToDisplay.substring(displayPosition, numberOfCharacters);

		DialogBox db = (DialogBox) target;
		db.setText(partialText);
		// action is complete when all characters have been displayed
		return (numberOfCharacters >= textToDisplay.length());
	}
}
