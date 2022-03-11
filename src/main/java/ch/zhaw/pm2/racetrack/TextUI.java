package ch.zhaw.pm2.racetrack;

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

    public void printNoFileFound() {
        textTerminal.println("No track found in folder track");
    }

    public void printNoFolderFound() {
        textTerminal.println("No track Folder found");
    }

    public void askToEndTextTerminal() {
        boolean endIt = textIO.newBooleanInputReader().read("Would you like to end the program?");

        if (endIt) {
            textIO.dispose();
        } else {
            askToEndTextTerminal();
        }
    }

    /**
     * Ask which track should be selected from File.
     *
     * @return the track file
     */
    public File getTrackFile(File[] trackFileList) {

        ArrayList<String> trackNames = new ArrayList<>();


        for (File track : trackFileList) {
            trackNames.add(getFileNameWithoutExtension(track));
        }

        String trackName = textIO.newStringInputReader().withNumberedPossibleValues(trackNames).read("Choose a track:");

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
        } catch (Exception e) {
            e.printStackTrace();
            fileName = "";
        }

        return fileName;

    }


}
