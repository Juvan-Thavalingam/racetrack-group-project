package ch.zhaw.pm2.racetrack.userInterface;

import java.util.HashMap;
import java.util.Map;

/**
 * This class handles all kind of messages.
 *
 * @author Labinot Ismaili, Philipp Schiess, Juvan Thavalingam, Philemon Wildberger
 * @version 1.0
 */
public class Message {

    Map<String, String> instructionList = new HashMap<>();
    Map<String, String> informationList = new HashMap<>();
    Map<String, String> errorList = new HashMap<>();

    /**
     * Creates a Message object with three initialised lists.
     */
    public Message() {
        initInstruction();
        initInformation();
        initErrors();
    }

    /**
     * This method initialise the instruction message list.
     */
    private void initInstruction() {
        instructionList.put("chooseTrack", "\nPlease choose a track");
        instructionList.put("chooseStrategy", "\nPlease choose a strategy for the car");
        instructionList.put("chooseDirection", stringChooseDirection());
    }

    /**
     * This method initialise the information message list.
     */
    private void initInformation() {
        informationList.put("welcome", "Welcome to RaceTrack.");
    }

    /**
     * This method initialise the error message list.
     */
    private void initErrors() {
        errorList.put("noTrack", "\nNo track file found in the folder track");
        errorList.put("noTrackFolder","\nNo track Folder found");
        errorList.put("invalidTrack", "\nInvalid Track, please choose a different one.");
    }

    private String stringChooseDirection() {
        return "\nPlease enter a number for the direction you choose:\n" +
            "1 2 3 \t1 = Up Left \t2 = Up \t3 = Up Right\n" +
            "4 5 6 \t4 = Up Left \t5 = Up \t6 = Up Right\n" +
            "7 8 9 \t7 = Up Left \t8 = Up \t9 = Up Right\n";
    }

    /**
     * This method returns the corresponding instruction.
     *
     * @param key for the message
     * @return related message
     */
    public String getInstruction(String key) {
        return instructionList.get(key);
    }

    /**
     * This method returns the corresponding information.
     *
     * @param key for the message
     * @return related message
     */
    public String getInformation(String key) {
        return informationList.get(key);
    }

    /**
     * This method returns the corresponding error.
     *
     * @param key for the message
     * @return related message
     */
    public String getError(String key) {
        return errorList.get(key);
    }
}
