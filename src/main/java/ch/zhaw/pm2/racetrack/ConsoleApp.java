package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification;
import ch.zhaw.pm2.racetrack.strategy.MoveStrategy;
import org.beryx.textio.TextTerminal;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConsoleApp {
    private TextUI textUI;
    private Map<Car, MoveStrategy> moveStrategies;
    private Map<Car, Config.StrategyType> strategies;
    private Track track;
    private String trackName;
    private Game game;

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
        trackName = selectTrack();
        moveStrategies = new HashMap<>();

            try {
                track = new Track(new File(new File("tracks"), trackName));
            } catch (FileNotFoundException | InvalidTrackFormatException e) {
                System.out.println("ERROR: " + e);
            }//TODO: InvalidTrackException

            game = new Game(track);

         }
    private String selectTrack() {
    //Todo
        return null;
    }
}
