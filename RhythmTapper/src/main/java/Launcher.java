import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import game.RhythmGame;

public class Launcher {
	public static void main(String[] args) {
		Lwjgl3ApplicationConfiguration configuration = new Lwjgl3ApplicationConfiguration();
		configuration.setTitle("Rhythm Tapper");
		configuration.setWindowedMode(800, 600);
		new Lwjgl3Application(new RhythmGame(), configuration);
	}
}
