package ch.zhaw.pm2.racetrack;

import java.io.File;

public class ConsoleApp {
    private TextUI textUI;
    private final static String folder = "./tracks";
    private final File[] tracks = new File(folder).listFiles(pathname -> pathname.getName().toLowerCase().endsWith(".txt")
        || pathname.isDirectory());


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
        System.out.println(textUI.getTrackFile(tracks));
        textUI.endTextTerminal();
    }

}
