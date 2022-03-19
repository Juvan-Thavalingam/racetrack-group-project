package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.userInterface.UserInterface;

import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.ERROR;
import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.INFORMATION;

import java.io.File;
import java.io.FileNotFoundException;

public class GameController {
    private UserInterface userInterface;
    private Track track;

    public GameController() {
        userInterface = new UserInterface();
    }

    public void run() {
        setup();
    }

    private void setup() {
        userInterface = new UserInterface();
        userInterface.printMessage(INFORMATION, "welcome");
        initTrack();

        //TEST
        userInterface.printTrack(track.toString());

    }

    private void initTrack() {
        File trackFile = userInterface.selectTrackFile();

        try {
            track = new Track(trackFile);
        } catch (FileNotFoundException exception) {
            userInterface.printMessage(ERROR, "noTrack");
            userInterface.closeTerminal();
        } catch (InvalidTrackFormatException exception){
            userInterface.printMessage(ERROR, "invalidTrack");
            userInterface.closeTerminal();
        }

    }
}
