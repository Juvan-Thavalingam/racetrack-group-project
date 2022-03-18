package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.userInterface.UserInterface;
import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.INFORMATION;

import java.io.File;
import java.io.FileNotFoundException;

public class GameController {
    private UserInterface userInterface;
    private Track track;

    public GameController() {
        userInterface = new UserInterface();
    }

    public void run() throws InvalidTrackFormatException, FileNotFoundException {
        setup();
    }

    private void setup() throws InvalidTrackFormatException, FileNotFoundException {
        userInterface = new UserInterface();
        userInterface.printMessage(INFORMATION, "welcome");
        File trackFile = userInterface.selectTrackFile();
        System.out.println(trackFile);
        track = new Track(trackFile);
        userInterface.printTrack(track.toString());

    }
}
