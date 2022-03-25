package ch.zhaw.pm2.racetrack.userInterface;


import ch.zhaw.pm2.racetrack.PositionVector.*;
import ch.zhaw.pm2.racetrack.given.ConfigSpecification.*;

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
    public boolean askNewGame() {
        return terminal.askNewGame();
    }

    @Override
    public void closeGame() {
        terminal.clearTerminal();
        terminal.closeGame();
    }

    @Override
    public void printMessage(PrintType type, String key) {
        switch (type) {
            case INSTRUCTION -> terminal.printInstructionMessage(key);
            case INFORMATION -> terminal.printInformationMessage(key);
            case ERROR -> terminal.printErrorMessage(key);
        }
    }

    public void printMessage(String message) {
        terminal.printMessage(message);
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

    @Override //TODO: Better names for clean code.
    public File selectFile(FileType fileType) {

        ArrayList<String> fileNameList = new ArrayList<>();

        File[] fileList;
        fileList = getFileList(fileType);

        for (File track : fileList) {
            fileNameList.add(getFileNameWithoutExtension(track));
        }

        String trackName = terminal.getTrackName(fileNameList);

        for (int i = 0; i < fileNameList.size(); i++) {
            if (trackName.equals(getFileNameWithoutExtension(fileList[i]))) {
                return fileList[i];
            }
        }
        return fileList[EMPTY];
    }

    private String getFileNameWithoutExtension(File file) {
        String fileName = "";

            if (file != null && file.exists()) {
                String name = file.getName();
                fileName = name.replaceFirst("[.][^.]+$", "");
            }
        return fileName;
    }

    private File[] getFileList(FileType fileType) {
        File[] fileList = switch (fileType) {
            case TRACK_FILE -> new File("./tracks").listFiles(pathname -> pathname.getName().toLowerCase().endsWith(".txt"));
            case MOVE_FILE -> new File("./moves").listFiles(pathname -> pathname.getName().toLowerCase().endsWith(".txt"));
        };

        try {
            return fileList;
        } catch (NullPointerException exception) {
            printMessage(ERROR, "noFolder");
        }
        return fileList;
    }
}
