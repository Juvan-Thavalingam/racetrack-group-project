package ch.zhaw.pm2.racetrack.userInterface;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification;
import org.beryx.textio.TerminalProperties;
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

public class Terminal {

    private final org.beryx.textio.TextIO textIO;
    private final TextTerminal<?> textTerminal; //ask
    private TerminalProperties<?> terminalProperties;
    private final Message message;

    private final static int PANEL_WIDTH = 900;
    private final static int PANEL_HEIGHT = 900;


    public Terminal() {
        textIO = TextIoFactory.getTextIO();
        message = new Message();
        textTerminal = textIO.getTextTerminal();
        initializeTerminal();
    }

    private void initializeTerminal() {
        terminalProperties = textTerminal.getProperties();
        terminalProperties.setPaneDimension(PANEL_WIDTH, PANEL_HEIGHT);
        textTerminal.setBookmark("EmptyScreen");
    }

    public void printInstructionMessage(String key) {
        textTerminal.println(message.getInformation(key));
    }

    public void printInformationMessage(String key) {
        textTerminal.println(message.getInformation(key));
    }

    public void printErrorMessage(String key) {
        textTerminal.println(message.getError(key));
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

    /**
     * Ask which Strategy should be selected for the specific car.
     *
     * @param carId specific car ID
     * @return the Strategy Enum
     */
    public ConfigSpecification.StrategyType selectStrategy(char carId) {
        return textIO.newEnumInputReader(ConfigSpecification.StrategyType.class).read();
    }
}
