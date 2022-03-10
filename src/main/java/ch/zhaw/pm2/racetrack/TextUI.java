package ch.zhaw.pm2.racetrack;

import org.beryx.textio.TerminalProperties;
import org.beryx.textio.TextIO;
import org.beryx.textio.TextIoFactory;
import org.beryx.textio.TextTerminal;

import java.io.File;
import java.util.List;

/**
 * This class is for all the input of the race game. It uses TextIO to read the input
 * from the console.
 *
 * @author Philipp
 */

public class TextUI {

    private final TextIO textIO;
    private final TextTerminal textTerminal;
    private TerminalProperties terminalProperties;
    private final static int PANEL_WIDTH = 900;
    private final static int PANEL_HEIGHT = 900;


    public TextUI() {
        textIO = TextIoFactory.getTextIO();
        textTerminal = textIO.getTextTerminal();
        initializeTerminal();
    }

    private void initializeTerminal() {
        terminalProperties = textTerminal.getProperties();
        terminalProperties.setPaneDimension(PANEL_WIDTH, PANEL_HEIGHT);
        textTerminal.setBookmark("EmptyScreen");
    }

    public void printWelcome() {
        textTerminal.println("Welcome to RaceTrack.");
    }

    public void endTextTerminal() {
        boolean endIt = textIO.newBooleanInputReader().read("Would you like to end the program?");

        if (endIt) {
            textIO.dispose();
        } else {
            endTextTerminal();
        }
    }

    public String chooseTrack(List<String> availableTracks) {
        return textIO.newStringInputReader().withNumberedPossibleValues(availableTracks).read("Select a track file:");
    }

    public String chooseStrategy(Car car, List<String> availableMoves) {
        return textIO.newStringInputReader().withNumberedPossibleValues(availableMoves).read("Select strategy for car (" + car.getCarID() + "):");
    }

    /**
     * Ask which track should be selected from File.
     *
     * @return the track file
     */
    public File getTrackFile(File[] tracks) {
        return textIO.<File>newGenericInputReader(null).withNumberedPossibleValues(tracks).read("Choose a track:");
    }

}
