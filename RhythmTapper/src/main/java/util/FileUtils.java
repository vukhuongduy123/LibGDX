package util;

import com.badlogic.gdx.files.FileHandle;

public class FileUtils {

	public static FileHandle getMusicFileHandle() {
		return new FileHandle("D:\\LibGDXTutorial\\RhythmTapper\\src\\main\\resources\\assets\\FunkyJunky.mp3");
	}

	public static FileHandle getTextFileHandle() {
		return new FileHandle("D:\\LibGDXTutorial\\RhythmTapper\\src\\main\\resources\\assets\\FunkyJunky.key");
	}

}
