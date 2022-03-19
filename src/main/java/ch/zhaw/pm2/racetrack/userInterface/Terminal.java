package ch.zhaw.pm2.racetrack.userInterface;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification.StrategyType;
import org.beryx.textio.TerminalProperties;
import org.beryx.textio.TextIoFactory;
import org.beryx.textio.TextTerminal;

import java.awt.*;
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
    private final static int PANEL_HEIGHT = 700;
    private static final Color BACKGROUND_COLOR = Color.BLACK;
    private static final Color OUTPUT_COLOR = Color.ORANGE;
    private static final Color INPUT_COLOR = Color.RED;


    public Terminal() {
        textIO = TextIoFactory.getTextIO();
        message = new Message();
        textTerminal = textIO.getTextTerminal();
        initializeTerminal();
    }

    private void initializeTerminal() {
        terminalProperties = textTerminal.getProperties();
        textTerminal.setBookmark("Clear");

        terminalProperties.setPromptBold(true);
        terminalProperties.setInputBold(true);

        terminalProperties.setPaneDimension(PANEL_WIDTH, PANEL_HEIGHT);
        terminalProperties.setPaneBackgroundColor(BACKGROUND_COLOR);
        terminalProperties.setInputColor(INPUT_COLOR);
        terminalProperties.setPromptColor(OUTPUT_COLOR);
    }

    public void printTrack(String track) {
        textTerminal.print(track);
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
     * Clears the Terminal from content.
     */
    public void clearTerminal() {
        textTerminal.resetToBookmark("Clear");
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
        textTerminal.printf(message.getInstruction("chooseStrategy") + " '%c'", carId);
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
