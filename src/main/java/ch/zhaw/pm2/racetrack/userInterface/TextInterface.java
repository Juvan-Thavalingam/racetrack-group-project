package ch.zhaw.pm2.racetrack.userInterface;


import ch.zhaw.pm2.racetrack.PositionVector.*;
import ch.zhaw.pm2.racetrack.given.ConfigSpecification.StrategyType;
import ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType;

import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.*;

import java.io.File;
import java.util.ArrayList;

public class TextInterface implements UserInterface {
    private final Terminal terminal;
    private static final int EMPTY = 0;

    public TextInterface() {
        terminal = new Terminal();
    }

    @Override
    public void closeTerminal() {
        terminal.closeTerminal();
    }

    @Override
    public void printMessage(PrintType type, String key) {
        switch (type) {
            case INSTRUCTION -> terminal.printInstructionMessage(key);
            case INFORMATION -> terminal.printInformationMessage(key);
            case ERROR -> terminal.printErrorMessage(key);
        }
    }

    public void printWhosTurn(char carId) {
        terminal.printWhosTurn(carId);
    }

    public void printWhoHasWon(char carId) {
        terminal.printWhoHasWon(carId);
    }

    @Override
    public void printTrack(String track) {
        terminal.clearTerminal();
        terminal.printTrack(track);
    }

    @Override
    public void clearTerminal() {
        terminal.clearTerminal();
    }

    @Override
    public StrategyType selectStrategyType(char carId) {
        return terminal.getStrategy(carId);
    }

    @Override
    public Direction selectDirection() {
        return terminal.getDirection();
    }

    @Override
    public File selectTrackFile() {

        ArrayList<String> trackNameList = new ArrayList<>();

        File[] trackFileList = getTrackFileList();

        for (File track : trackFileList) {
            trackNameList.add(getFileNameWithoutExtension(track));
        }

        String trackName = terminal.getTrackName(trackNameList);

        for (int i = 0; i < trackNameList.size(); i++) {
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

    private File[] getTrackFileList() {
        File[] trackFileList;
        trackFileList = new File("./tracks").listFiles(pathname -> pathname.getName().toLowerCase().endsWith(".txt")); //lambda expression for Filter.

        try {
            return trackFileList;
        } catch (NullPointerException exception) {
            printMessage(ERROR, "noTrackFolder");
        }
        return trackFileList;
    }
}
