package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.userInterface.TextUI;

import java.io.File;

public class ConsoleApp {
    private TextUI textUI;
    private static final int EMPTY = 0;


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
        initializeTrackFileList();
    }

    private void initializeTrackFileList() {
        File[] trackFileList = new File("./tracks").listFiles(pathname -> pathname.getName().toLowerCase().endsWith(".txt")); //lambda expression for Filter.

        try {
            if (trackFileList.length == EMPTY) {
                textUI.printNoFileFound();
                textUI.askToEndTextTerminal();
            } else {
                File track = textUI.getTrackFile(trackFileList);
                System.out.println(track);
            }
        } catch (NullPointerException exception) {
            textUI.printNoFolderFound();
            textUI.askToEndTextTerminal();
        }

        //TODO: Ask
        /*if (trackFileList == null){
            textUI.printNoFolderFound();
            textUI.askToEndTextTerminal();
        }
        if (trackFileList.length == EMPTY) {
            textUI.printNoFileFound();
            textUI.askToEndTextTerminal();
        } else {
            File track = textUI.getTrackFile(trackFileList);
            System.out.println(track);
        }*/
    }
}
