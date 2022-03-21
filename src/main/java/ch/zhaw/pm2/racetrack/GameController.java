package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification;
import ch.zhaw.pm2.racetrack.userInterface.TextInterface;

import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.ERROR;
import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.INFORMATION;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public class GameController {
    private TextInterface textInterface;
    private Track track;

    public GameController() {
        textInterface = new TextInterface();
    }

    public void run() {
        setup();
    }

    private void setup() {
        textInterface = new TextInterface();
        textInterface.printMessage(INFORMATION, "welcome");


        initTrack();

        //Testing
        textInterface.printTrack(track.toString());
    }

    private void initTrack() {
        File trackFile = textInterface.selectTrackFile();

        try {
            track = new Track(trackFile);
        } catch (FileNotFoundException exception) {
            textInterface.printMessage(ERROR, "noTrack");
            textInterface.closeTerminal();
        } catch (InvalidTrackFormatException exception) {
            textInterface.printMessage(ERROR, "invalidTrack");
            textInterface.closeTerminal();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
