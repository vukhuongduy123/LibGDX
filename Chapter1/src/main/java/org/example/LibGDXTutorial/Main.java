package org.example.LibGDXTutorial;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;

public class Main {
	public static void main(String[] args) {
		HelloWorldImage myProgram = new HelloWorldImage();
		new Lwjgl3Application(myProgram);
	}
}
