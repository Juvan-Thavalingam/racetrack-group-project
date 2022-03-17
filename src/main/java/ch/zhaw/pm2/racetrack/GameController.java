package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.userInterface.UserInterface;
import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.INFORMATION;

import java.io.File;

public class GameController {
    private UserInterface userInterface;

    public GameController() {
        userInterface = new UserInterface();
    }

    public void run() {
        setup();
    }


    private void setup() {
        userInterface = new UserInterface();
        userInterface.printMessage(INFORMATION, "welcome");
        File track = userInterface.selectTrackFile();
    }

}
