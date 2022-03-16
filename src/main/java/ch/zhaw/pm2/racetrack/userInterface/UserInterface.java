package ch.zhaw.pm2.racetrack.userInterface;


import ch.zhaw.pm2.racetrack.given.ConfigSpecification.StrategyType;
import ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType;
import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.PrintType.*; //TODO: ask


import java.io.File;
import java.util.ArrayList;

public class UserInterface {
    private final Terminal terminal;
    private static final int EMPTY = 0;

    public UserInterface() {
        terminal = new Terminal();
    }

    //TODO: ask
    public void closeTerminal() {
        terminal.closeTerminal();
    }

    public void printMessage(PrintType type, String key) {
        switch (type) {
            case INSTRUCTION -> terminal.printInstructionMessage(key);
            case INFORMATION -> terminal.printInformationMessage(key);
            case ERROR -> terminal.printErrorMessage(key);
        }
    }

    public StrategyType selectStrategyType(char carId) {
       return terminal.getStrategy(carId);
    }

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
        File[] trackFileList = new File("./tracks").listFiles(pathname -> pathname.getName().toLowerCase().endsWith(".txt")); //lambda expression for Filter.

        try {
            if (trackFileList.length == EMPTY) {
                printMessage(ERROR, "noTrack");
                System.out.println("no File found"); //TODO: delete later
            } else {
                return trackFileList;
            }
        } catch (NullPointerException exception) {
            printMessage(ERROR, "noTrackFolder");
        }

        return null;

        //TODO: ask
        /*if (trackFileList == null){
            textUI.printNoFolderFound();
            textUI.askToEndTextTerminal();
        }
        if (trackFileList.length == EMPTY) {
            textUI.printNoFileFound();
            textUI.askToEndTextTerminal();
        } else {
            File track = textUI.getTrackFile(trackFileList);
            System.out.println(track);
        }*/
    }
}
