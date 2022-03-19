package ch.zhaw.pm2.racetrack.userInterface;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification.StrategyType;
import org.beryx.textio.TerminalProperties;
import org.beryx.textio.TextIoFactory;
import org.beryx.textio.TextTerminal;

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

    public void printTrack(String track) {
        textTerminal.print(track);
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
     * Ask which Track should be selected.
     *
     * @param trackNames List with all Track Names
     * @return The selected Track
     */
    public String getTrackName(ArrayList<String> trackNames) {
        return textIO.newStringInputReader().withNumberedPossibleValues(trackNames).read(message.getInstruction("chooseTrack"));
    }

    /**
     * Ask which Strategy should be selected for the specific car.
     *
     * @param carId specific car ID
     * @return the Strategy Enum
     */
    public StrategyType getStrategy(char carId) {
        return textIO.newEnumInputReader(StrategyType.class).read();
    }

    public void closeTerminal() {
        boolean endIt = textIO.newBooleanInputReader().read("Would you like to end the program?");
        if (endIt) {
            textIO.dispose();
        } else {
            //TODO: Was besseres?
            closeTerminal();
        }
    }
}
