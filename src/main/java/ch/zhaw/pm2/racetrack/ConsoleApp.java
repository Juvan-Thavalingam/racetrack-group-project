package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification.StrategyType;
import ch.zhaw.pm2.racetrack.userInterface.UserInterface;

import java.io.File;

import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.*;

public class ConsoleApp {
    private UserInterface userInterface;


    public static void main(String args[]) {
        new ConsoleApp().run();
        // TODO: startet den GameController
    }

    private void run() {
        setup();
    }

    private void setup() {
        userInterface = new UserInterface();
        userInterface.printMessage(INFORMATION, "welcome");
        File file = userInterface.selectTrackFile();
        System.out.println(file);
        StrategyType type = userInterface.selectStrategyType('A');
        System.out.println(type);
        userInterface.closeTerminal();
    }

    private void initializeStrategy() {
        StrategyType strategy = userInterface.selectStrategyType('A');
        System.out.println(strategy);
    }
}
