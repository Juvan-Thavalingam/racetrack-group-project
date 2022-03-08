package ch.zhaw.pm2.racetrack;

import java.io.File;

public class ConsoleApp {
    private TextUI textUI;
    private final File[] track = new File("./tracks").listFiles();


    public static void main(String args[]){
        System.out.println("Hello World!");

        new ConsoleApp().run();
        // TODO: startet den GameController
    }

    private void run() {
        setup();
    }



    private void setup() {

        textUI = new TextUI();
        textUI.printWelcome();
        textUI.getTrackFile(track);
        //textUI.endTextTerminal();
    }

}
