import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import game.HomeworkGame;

public class Launcher {
	public static void main(String[] args) {
		Lwjgl3ApplicationConfiguration configuration = new Lwjgl3ApplicationConfiguration();
		configuration.setTitle("Space Rock Tutorial");
		configuration.setWindowedMode(800, 600);
		new Lwjgl3Application(new HomeworkGame(), configuration);
	}
}
