package ch.zhaw.pm2.racetrack;

import java.io.File;

public class ConsoleApp {
    private TextUI textUI;
    private File[] trackFileList = null;

    public ConsoleApp() {
        trackFileList = new File("./tracks").listFiles(pathname -> pathname.getName().toLowerCase().endsWith(".txt")); //lambda expression for Filter.
    }


    public static void main(String args[]) {
        new ConsoleApp().run();
        // TODO: startet den GameController
    }

    private void run() {
        setup();
    }

    private void setup() {

        textUI = new TextUI();
        textUI.printWelcome();
        File track = textUI.getTrackFile(trackFileList);
        System.out.println(track.getName());
        textUI.endTextTerminal();
    }
}
