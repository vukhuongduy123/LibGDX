package data;

import com.badlogic.gdx.files.FileHandle;

import java.util.ArrayList;
import java.util.List;

public class SongData {
	private String songName;
	private float songDuration;
	private final List<KeyTime> keyTimes;
	private int keyTimeIndex;

	public static class KeyTime {
		private final String key;
		private final Float time;

		public KeyTime(String k, Float t) {
			key = k;
			time = t;
		}

		public String getKey() {
			return key;
		}

		public Float getTime() {
			return time;
		}

	}

	public SongData() {
		keyTimes = new ArrayList<>();
	}

	public void setSongName(String s) {
		songName = s;
	}

	public String getSongName() {
		return songName;
	}

	public void setSongDuration(float f) {
		songDuration = f;
	}

	public float getSongDuration() {
		return songDuration;
	}

	public void addKeyTime(String k, Float t) {
		keyTimes.add(new KeyTime(k, t));
	}

	public void resetIndex() {
		keyTimeIndex = 0;
	}

	public void advanceIndex() {
		keyTimeIndex++;
	}

	public KeyTime getCurrentKeyTime() {
		return keyTimes.get(keyTimeIndex);
	}

	public int keyTimeCount() {
		return keyTimes.size();
	}

	public boolean isFinished() {
		return keyTimeIndex >= keyTimeCount();
	}

	public void writeToFile(FileHandle file) {
		file.writeString(getSongName() + "\n", false);
		file.writeString(getSongDuration() + "\n", true);
		for (KeyTime keyTime : keyTimes) {
			String data = keyTime.getKey() + "," + keyTime.getTime() + "\n";
			file.writeString(data, true);
		}
	}

	public void readFromFile(FileHandle file) {
		String rawData = file.readString();
		String[] dataArray = rawData.split(System.lineSeparator());
		setSongName(dataArray[0]);
		setSongDuration(Float.parseFloat(dataArray[1]));
		keyTimes.clear();
		for (int i = 2; i < dataArray.length; i++) {
			String[] keyTimeData = dataArray[i].split(",");
			String key = keyTimeData[0];
			Float time = Float.parseFloat(keyTimeData[1]);
			keyTimes.add(new KeyTime(key, time));
		}
	}

}
