package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification;
import ch.zhaw.pm2.racetrack.strategy.MoveStrategy;
import org.beryx.textio.TextTerminal;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification.StrategyType;
import ch.zhaw.pm2.racetrack.userInterface.UserInterface;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.*;

public class ConsoleApp {
    private TextUI textUI;
    private Map<Car, MoveStrategy> moveStrategies;
    private Map<Car, Config.StrategyType> strategies;
    private Track track;
    private String trackName;
    private Game game;
    private UserInterface userInterface;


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
        List<String> availableTracks = getFilesFromSpecificFolder(new File("tracks"));
        return textUI.chooseTrack(availableTracks);
    }

    private void selectStrategy(Car car) {
        Config.StrategyType strategy = Config.StrategyType.NOTHING;

        List<String> availableMoves = getMoves();
        String selectedMove = textUI.chooseStrategy(car, availableMoves);

        if (selectedMove.equals("Do Nothing")) {
            strategy = Config.StrategyType.DO_NOT_MOVE;
        } else if (selectedMove.equals("Move list")) {
            strategy = Config.StrategyType.MOVE_LIST;
        } else if (selectedMove.equals("User input")) {
            strategy = Config.StrategyType.USER;
        }
    }

    private List<String> getMoves() {
        return new ArrayList<>(Arrays.asList("Do Nothing", "Move list", "User input", "Follow path"));
    }

    private List<String> getFilesFromSpecificFolder(File folder) {
        if (folder.exists()) {
            String[] fileName = folder.list();
            return new ArrayList<>(Arrays.asList(fileName));
        }
        return new ArrayList<>();
    }

}
