package ch.zhaw.pm2.racetrack.userInterface;

import ch.zhaw.pm2.racetrack.Car;
import ch.zhaw.pm2.racetrack.given.ConfigSpecification;
import ch.zhaw.pm2.racetrack.strategy.MoveStrategy;
import org.beryx.textio.TerminalProperties;
import org.beryx.textio.TextIO;
import org.beryx.textio.TextIoFactory;
import org.beryx.textio.TextTerminal;

import java.io.File;
import java.util.ArrayList;

/**
 * This class is for all the input of the race game. It uses TextIO to read the input
 * from the console.
 *
 * @author Philipp
 */

public class TextUI {

    private final TextIO textIO;
    private final TextTerminal<?> textTerminal; //ask
    private TerminalProperties<?> terminalProperties;
    private final Message message;

    private final static int PANEL_WIDTH = 900;
    private final static int PANEL_HEIGHT = 900;


    public TextUI() {
        textIO = TextIoFactory.getTextIO();
        message = new Message();
        textTerminal = textIO.getTextTerminal();
        initializeTerminal();
    }

    public void printWelcome() {
        textTerminal.println(message.getInformation("welcome"));

    }

    public void printNoFileFound() {
        textTerminal.println(message.getError("noTrack"));
    }

    public void printNoFolderFound() {
        textTerminal.println(message.getError("noTrackFolder"));
    }

    /**
     * Ask which track should be selected from File.
     *
     * @return the track file
     */
    public File selectTrackFile(File[] trackFileList) {

        ArrayList<String> trackNames = new ArrayList<>();


        for (File track : trackFileList) {
            trackNames.add(getFileNameWithoutExtension(track));
        }

        String trackName = textIO.newStringInputReader().withNumberedPossibleValues(trackNames).read(message.getInstruction("chooseTrack"));

        for (int i = 0; i < trackNames.size(); i++) {
            if (trackName.equals(getFileNameWithoutExtension(trackFileList[i]))) {
                return trackFileList[i];
            }
        }
        return null;
    }

    public ConfigSpecification.StrategyType selectStrategy(char carId) {
        return textIO.newEnumInputReader(ConfigSpecification.StrategyType.class).read();
    }

    private String getFileNameWithoutExtension(File file) {
        String fileName = "";

        try {
            if (file != null && file.exists()) {
                String name = file.getName();
                fileName = name.replaceFirst("[.][^.]+$", "");
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            fileName = "";
        }
        return fileName;
    }

    private void initializeTerminal() {
        terminalProperties = textTerminal.getProperties();
        terminalProperties.setPaneDimension(PANEL_WIDTH, PANEL_HEIGHT);
        textTerminal.setBookmark("EmptyScreen");
    }

    //TODO Delete, only debug method
    public void askToEndTextTerminal() {
        boolean endIt = textIO.newBooleanInputReader().read("Would you like to end the program?");

        if (endIt) {
            textIO.dispose();
        } else {
            askToEndTextTerminal();
        }
    }
}
