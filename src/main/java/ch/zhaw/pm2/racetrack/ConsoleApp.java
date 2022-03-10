package ch.zhaw.pm2.racetrack;

import java.io.File;
import java.util.ArrayList;

public class ConsoleApp {
    private TextUI textUI;
    private final File[] track = new File("./tracks").listFiles();
    private ArrayList<Character>carList = new ArrayList<>();


    public static void main(String args[]){
        System.out.println("Hello World!");

        new ConsoleApp().run();
        // TODO: startet den GameController
    }

    public ArrayList<Character> getCarList(){
        return carList;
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
